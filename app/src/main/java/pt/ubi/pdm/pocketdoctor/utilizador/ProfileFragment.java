package pt.ubi.pdm.pocketdoctor.utilizador;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;

public class ProfileFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    private TextView txtNome, txtUtente, txtHospital;
    private TextView txtMorada, txtCidade, txtDistrito, txtSexo, txtIdade, txtCodigoPostal;
    private Button BTlogout;

    private ImageView btnEditar;


    private FirebaseFirestore db;
    private FirebaseAuth auth;

    // User info
    private String tipoUser;
    private String idUser;

    public ProfileFragment() {

    }

    public static ProfileFragment newInstance(String param1, String param2) {
        ProfileFragment fragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);


        txtNome     = view.findViewById(R.id.txtNome);
        txtUtente   = view.findViewById(R.id.txtUtente);
        txtHospital = view.findViewById(R.id.txtHospital);

        txtMorada   = view.findViewById(R.id.txtMorada);
        txtCidade   = view.findViewById(R.id.txtCidade);
        txtDistrito = view.findViewById(R.id.txtDistrito);
        txtSexo     = view.findViewById(R.id.txtSexo);
        txtIdade    = view.findViewById(R.id.txtIdade);
        txtCodigoPostal = view.findViewById(R.id.txtCodigoPostal);

        BTlogout = view.findViewById(R.id.BTlogout);

        btnEditar = view.findViewById(R.id.btnEditar);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();


        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);

        tipoUser = prefs.getString("tipo", "PACIENTE"); // default PACIENTE
        idUser = auth.getCurrentUser().getUid();

        if (idUser == null) {
            Toast.makeText(getContext(), "Erro: utilizador não encontrado", Toast.LENGTH_SHORT).show();
            return view;
        }


        String nomeSP = prefs.getString("nome", null);
        if (nomeSP != null) {
            txtNome.setText(nomeSP);
        }

        if ("MEDICO".equals(tipoUser)) {
            carregarPerfilMedico();
        } else {
            carregarPerfilPaciente();
        }


        BTlogout.setOnClickListener(v -> {
            auth.signOut();


            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            Intent intent = new Intent(getContext(), MainActivity.class);
            startActivity(intent);

            if (getActivity() != null) {
                getActivity().finish();
            }
        });
        Log.d("oupa ", "Idade Long: " + idUser);

        btnEditar.setOnClickListener(v -> {
            // Ir para EditProfileFragment
            pt.ubi.pdm.pocketdoctor.EditProfileFragment editProfileFragment = new pt.ubi.pdm.pocketdoctor.EditProfileFragment();
            if (getActivity() != null) {
                getActivity()
                        .getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, editProfileFragment)
                        .addToBackStack(null)
                        .commit();
            }
        });


        return view;
    }

    private void carregarPerfilPaciente() {
        db.collection("Utilizadores")
                .document(idUser)
                .get()
                .addOnSuccessListener(d -> {

                    if (!d.exists()) {
                        Toast.makeText(getContext(),
                                "Dados do paciente não encontrados.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    txtNome.setText(d.getString("nome"));
                    txtUtente.setText("N.º Utente: " + d.getString("utente"));
                    txtHospital.setText(d.getString("hospital"));

                    txtMorada.setText("Morada: " + d.getString("morada"));
                    txtCodigoPostal.setText("Código Postal: " + d.getString("codigo_postal"));
                    txtCidade.setText("Cidade: " + d.getString("cidade"));
                    txtDistrito.setText("Distrito: " + d.getString("distrito"));
                    txtSexo.setText("Sexo: " + d.getString("sexo"));

                    Long idade = d.getLong("idade");
                    txtIdade.setText("Idade: " + (idade != null ? idade + " anos" : "—"));
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(),
                                "Erro ao carregar perfil do paciente", Toast.LENGTH_SHORT).show()
                );
    }


    private void carregarPerfilMedico() {
        db.collection("Medico")
                .document(idUser)
                .get()
                .addOnSuccessListener(d -> {

                    if (!d.exists()) {
                        Toast.makeText(getContext(),
                                "Dados do médico não encontrados.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    txtNome.setText(d.getString("nome"));
                    txtUtente.setText("N.º Ordem: " + d.getString("numOrdemMedico"));
                    txtHospital.setText(d.getString("hospitalPrincipal"));

                    txtMorada.setText("Especialidade: " + d.getString("especialidade"));
                    txtCidade.setText("");
                    List<String> listaHospitais = (List<String>) d.get("hospitais");
                    List<String> nomes = new ArrayList<>();

                    for (String idHosp : listaHospitais) {
                        db.collection("Hospital")
                                .document(idHosp)
                                .get()
                                .addOnSuccessListener(doc -> {
                                    nomes.add(doc.getString("nome"));
                                    txtCodigoPostal.setText("Hospitais: \n->" + TextUtils.join("\n->", nomes));
                                });
                    }
                    txtDistrito.setText("");
                    txtSexo.setText("");

                    txtIdade.setText("");
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(),
                                "Erro ao carregar perfil do médico", Toast.LENGTH_SHORT).show()
                );
    }

}
