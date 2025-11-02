package pt.ubi.pdm.pocketdoctor;

import android.app.AlertDialog;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Toast;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;

import java.util.concurrent.TimeUnit;

public class LoginPacienteFragment extends Fragment {

    private TextInputEditText etTelLoginPaciente;
    private Button btnLoginPaciente;
    private TextView tvRegisterP;
    private FirebaseAuth auth;
    private String verificationId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_login_paciente, container, false);

        etTelLoginPaciente = view.findViewById(R.id.etTelLoginPaciente);
        btnLoginPaciente = view.findViewById(R.id.btnLoginPaciente);
        tvRegisterP = view.findViewById(R.id.tvRegisterP);

        auth = FirebaseAuth.getInstance();

        // Enviar otp ao clicar no botão "Login"
        btnLoginPaciente.setOnClickListener(v -> {
            String telemovel = etTelLoginPaciente.getText().toString().trim();

            if (telemovel.isEmpty()) {
                Toast.makeText(getActivity(), "Insira o número de telemóvel", Toast.LENGTH_SHORT).show();
                return;
            }

            // Adiciona o prefixo do país se faltar
            if (!telemovel.startsWith("+")) {
                telemovel = "+351" + telemovel;
            }

            enviarCodigo(telemovel);
        });

        tvRegisterP.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), RegistoActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void enviarCodigo(String phoneNumber) {
        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(auth)
                .setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(requireActivity())
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                        // Se o otp for detetado automaticamente
                        signInWithCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Toast.makeText(getActivity(), "Falha: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onCodeSent(@NonNull String id,
                                           @NonNull PhoneAuthProvider.ForceResendingToken token) {
                        super.onCodeSent(id, token);
                        verificationId = id;
                        pedirCodigoOTP();
                    }
                })
                .build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    //Veificar o utilizador através do codigo otp
    private void pedirCodigoOTP() {
        EditText codigoOtp = new EditText(getActivity());
        codigoOtp.setHint("Insira o código OTP");

        new AlertDialog.Builder(getActivity())
                .setTitle("Verificação do telemóvel")
                .setMessage("Insira o código que recebeu por SMS")
                .setView(codigoOtp)
                .setPositiveButton("Verificar", (dialog, which) -> {
                    String codigo = codigoOtp.getText().toString().trim();
                    if (codigo .isEmpty()) {
                        Toast.makeText(getActivity(), "Código inválido", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verificationId, codigo );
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
                        Toast.makeText(getActivity(), "Login efetuado com sucesso!", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getActivity(), MainMenuActivity.class);
                        startActivity(intent);
                        requireActivity().finish();
                    } else {
                        Toast.makeText(getActivity(), "Erro ao fazer login: " +
                                task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
