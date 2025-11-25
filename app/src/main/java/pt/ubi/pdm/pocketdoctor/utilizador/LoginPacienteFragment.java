package pt.ubi.pdm.pocketdoctor.utilizador;

import static android.content.ContentValues.TAG;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;

import java.util.concurrent.TimeUnit;

import pt.ubi.pdm.pocketdoctor.R;

public class LoginPacienteFragment extends Fragment {

    private TextInputEditText etIdentifier, etPassword;
    private TextInputLayout layoutIdentifier, layoutPassword;

    private MaterialButton btnEmail, btnTelefone;
    private FirebaseAuth auth;

    private String TipoLogin = "EMAIL";
    private String verificationId;

    private View view;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_login_paciente, container, false);

        // Referências
        btnEmail = view.findViewById(R.id.btnEmail);
        btnTelefone = view.findViewById(R.id.btnTelemovel);

        layoutIdentifier = view.findViewById(R.id.layoutIdentifier);
        layoutPassword = view.findViewById(R.id.layoutPassword);

        etIdentifier = view.findViewById(R.id.etTelLoginPaciente);
        etPassword = view.findViewById(R.id.PasswordLoginPaciente);

        auth = FirebaseAuth.getInstance();

        // Estado inicial → Email
        selecionarTipoLogin("EMAIL");
        configurarEmailMode();

        // Listeners dos botões
        btnEmail.setOnClickListener(v -> {
            selecionarTipoLogin("EMAIL");
            configurarEmailMode();
        });

        btnTelefone.setOnClickListener(v -> {
            selecionarTipoLogin("TELEMÓVEL");
            configurarTelemovelMode();
        });

        view.findViewById(R.id.btnLoginPaciente).setOnClickListener(v -> processarLogin());

        view.findViewById(R.id.tvRegisterP).setOnClickListener(v -> {
            startActivity(new Intent(requireActivity(), RegistoActivity.class));
        });

        return view;
    }

    // Modo para login por Email
    private void configurarEmailMode() {
        layoutIdentifier.setHint("Email");
        etIdentifier.setHint("Email");
        etIdentifier.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);

        layoutPassword.setVisibility(View.VISIBLE);
    }

    // Modo para login por Telemóvel (OTP)
    private void configurarTelemovelMode() {
        layoutIdentifier.setHint("Telemóvel");
        etIdentifier.setHint("Telemóvel (XXXXXXXXX)");
        etIdentifier.setInputType(InputType.TYPE_CLASS_PHONE);

        layoutPassword.setVisibility(View.GONE); // OTP → sem password
    }

    // Lógica de login
    private void processarLogin() {
        String identifier = etIdentifier.getText().toString().trim();

        if (TipoLogin.equals("EMAIL")) {
            String password = etPassword.getText().toString();

            if (identifier.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Preencha email e password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Chamada para login por email
            signInWithEmailPassword(identifier, password);

        } else if (TipoLogin.equals("TELEMÓVEL")) {

            if (identifier.isEmpty()) {
                Toast.makeText(requireContext(), "Insira o número de telemóvel", Toast.LENGTH_SHORT).show();
                return;
            }

            // Adicionar prefixo se faltar
            if (!identifier.startsWith("+")) {
                identifier = "+351" + identifier;
            }

            enviarCodigo(identifier);
        }
    }

    // Alterar cores dos botões
    private void selecionarTipoLogin(String login) {
        TipoLogin = login;

        int ativo = Color.parseColor("#6495ED");
        int inativo = Color.parseColor("#CCCCCC");

        if (login.equals("EMAIL")) {
            btnEmail.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnEmail.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white));

            btnTelefone.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnTelefone.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.black));
        } else {
            btnTelefone.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnTelefone.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white));

            btnEmail.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnEmail.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.black));
        }

        Log.d(TAG, "Tipo de login selecionado: " + TipoLogin);
    }

    // Login com Email
    private void signInWithEmailPassword(String email, String password) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        iniciarMainMenu();
                    } else {
                        Toast.makeText(requireContext(), "Erro: " +
                                task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    // Enviar OTP
    private void enviarCodigo(String phoneNumber) {
        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(auth)
                .setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(requireActivity())
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                    @Override
                    public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                        signInWithCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Toast.makeText(getActivity(), "Falha: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onCodeSent(@NonNull String id,
                                           @NonNull PhoneAuthProvider.ForceResendingToken token) {
                        verificationId = id;
                        pedirCodigoOTP();
                    }
                })
                .build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    // Caixa de diálogo OTP
    private void pedirCodigoOTP() {
        EditText codigoOtp = new EditText(getActivity());
        codigoOtp.setHint("Insira o código OTP");

        new AlertDialog.Builder(getActivity())
                .setTitle("Verificação do telemóvel")
                .setMessage("Insira o código que recebeu por SMS")
                .setView(codigoOtp)
                .setPositiveButton("Verificar", (dialog, which) -> {
                    String codigo = codigoOtp.getText().toString().trim();
                    if (codigo.isEmpty()) {
                        Toast.makeText(getActivity(), "Código inválido", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verificationId, codigo);
                    signInWithCredential(credential);
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();
    }

    private void signInWithCredential(PhoneAuthCredential credential) {
        auth.signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        iniciarMainMenu();
                    } else {
                        Toast.makeText(getActivity(), "Erro ao fazer login: " +
                                task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void iniciarMainMenu() {
        Toast.makeText(getActivity(), "Login efetuado com sucesso!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(getActivity(), MainMenuActivity.class));
        requireActivity().finish();
    }
}
