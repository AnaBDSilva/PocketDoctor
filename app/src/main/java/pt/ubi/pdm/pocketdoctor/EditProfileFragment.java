package pt.ubi.pdm.pocketdoctor;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import pt.ubi.pdm.pocketdoctor.R;

public class EditProfileFragment extends Fragment {

    private TextInputEditText editMorada, editCidade, editDistrito, editTelemovel,
            editEmail, editOldPwd, editNewPwd, editConfirmPwd;

    private FirebaseFirestore db;
    private FirebaseAuth auth;
    private FirebaseUser user;

    private String idUser;
    private String tipoUser;

    public EditProfileFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_edit_profile_fragment, container, false);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        user = auth.getCurrentUser();

        SharedPreferences prefs = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);
        idUser = prefs.getString("idUser", null);
        tipoUser = prefs.getString("tipo", "PACIENTE");

        editMorada = view.findViewById(R.id.editMorada);
        editCidade = view.findViewById(R.id.editCidade);
        editDistrito = view.findViewById(R.id.editDistrito);
        editTelemovel = view.findViewById(R.id.editTelemovel);
        editEmail = view.findViewById(R.id.editEmail);

        editOldPwd = view.findViewById(R.id.editOldPwd);
        editNewPwd = view.findViewById(R.id.editNewPwd);
        editConfirmPwd = view.findViewById(R.id.editConfirmPwd);

        configurarUIporTipo(view);

        carregarDados();

        view.findViewById(R.id.btnGuardar).setOnClickListener(v -> guardar());
        view.findViewById(R.id.btnCancelar).setOnClickListener(v -> voltar());

        return view;
    }

    private void configurarUIporTipo(View view) {

        if ("MEDICO".equals(tipoUser)) {
            view.findViewById(R.id.inputMorada).setVisibility(View.GONE);
            view.findViewById(R.id.inputCidade).setVisibility(View.GONE);
            view.findViewById(R.id.inputDistrito).setVisibility(View.GONE);
        }
    }

    private void carregarDados() {

        String collection = "PACIENTE".equals(tipoUser) ? "Utilizadores" : "Medico";

        db.collection(collection)
                .document(idUser)
                .get()
                .addOnSuccessListener(doc -> {

                    editEmail.setText(doc.getString("email"));
                    editTelemovel.setText(doc.getString("telefone"));

                    if ("PACIENTE".equals(tipoUser)) {
                        editTelemovel.setText(doc.getString("telemovel"));
                        editMorada.setText(doc.getString("morada"));
                        editCidade.setText(doc.getString("cidade"));
                        editDistrito.setText(doc.getString("distrito"));
                    }
                });
    }

    private void guardar() {

        String novoEmail = editEmail.getText().toString().trim();

        if (!Patterns.EMAIL_ADDRESS.matcher(novoEmail).matches()) {
            editEmail.setError("Email inválido");
            return;
        }

        String collection = "PACIENTE".equals(tipoUser) ? "Utilizadores" : "Medico";

        // Atualizar Firestore
        if ("PACIENTE".equals(tipoUser)) {
            db.collection(collection)
                    .document(idUser)
                    .update(
                            "morada", editMorada.getText().toString(),
                            "cidade", editCidade.getText().toString(),
                            "distrito", editDistrito.getText().toString(),
                            "telemovel", editTelemovel.getText().toString(),
                            "email", novoEmail
                    );
        } else {
            db.collection(collection)
                    .document(idUser)
                    .update(
                            "telefone", editTelemovel.getText().toString(),
                            "email", novoEmail
                    );
        }

        // Atualizar email no auth
        if (!novoEmail.equals(user.getEmail())) {
            user.updateEmail(novoEmail);
        }

        // Password
        if (!TextUtils.isEmpty(editNewPwd.getText())) {
            alterarPassword();
        } else {
            Toast.makeText(getContext(), "Informações guardadas com sucesso", Toast.LENGTH_SHORT).show();
            voltar();
        }
    }

    private void alterarPassword() {

        String oldPwd = editOldPwd.getText().toString();
        String newPwd = editNewPwd.getText().toString();
        String confirmPwd = editConfirmPwd.getText().toString();

        if (!newPwd.equals(confirmPwd)) {
            Toast.makeText(getContext(), "As passwords não coincidem", Toast.LENGTH_SHORT).show();
            return;
        }

        AuthCredential credential = EmailAuthProvider.getCredential(user.getEmail(), oldPwd);

        user.reauthenticate(credential).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                user.updatePassword(newPwd).addOnCompleteListener(t2 -> {
                    if (t2.isSuccessful()) {
                        Toast.makeText(getContext(), "Password alterada", Toast.LENGTH_SHORT).show();
                        voltar();
                    }
                });
            } else {
                Toast.makeText(getContext(), "Password atual incorreta", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void voltar() {
        requireActivity().getSupportFragmentManager().popBackStack();
    }
}
