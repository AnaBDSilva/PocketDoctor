package pt.ubi.pdm.pocketdoctor.utilizador.autenticação;


import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.concurrent.TimeUnit;

import pt.ubi.pdm.pocketdoctor.InicioMedicoFragment;
import pt.ubi.pdm.pocketdoctor.InicioPacienteFragment;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.utilizador.MainActivity;
import pt.ubi.pdm.pocketdoctor.utilizador.MenuMedicoActivity;
import pt.ubi.pdm.pocketdoctor.utilizador.MenuPacienteActivity;


public class LoginActivity extends AppCompatActivity {

    TextView tvMedico, tvPaciente, bannerText, forgotPass;
    View lineMedico, linePaciente;
    ImageView ImageViewBanner;

    private TextInputEditText etIdentifier, etPassword;
    private TextInputLayout layoutIdentifier, layoutPassword;

    private MaterialButton btnEmail, btnTelefone;
    private FirebaseAuth auth;

    private String TipoLogin = "EMAIL";
    private String verificationId;

    private String userType = "MEDICO";

    private FirebaseFirestore db;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tvMedico = findViewById(R.id.tvMedico);
        tvPaciente = findViewById(R.id.tvPaciente);
        lineMedico = findViewById(R.id.lineMedico);
        linePaciente = findViewById(R.id.linePaciente);
        forgotPass = findViewById(R.id.forgotPass);

        ImageViewBanner = findViewById(R.id.ImageViewBanner);
        bannerText = findViewById(R.id.bannerText);

        btnEmail = findViewById(R.id.btnEmail);
        btnTelefone = findViewById(R.id.btnTelemovel);

        layoutIdentifier = findViewById(R.id.layoutIdentifier);
        layoutPassword = findViewById(R.id.layoutPassword);

        etIdentifier = findViewById(R.id.etTelLogin);
        etPassword = findViewById(R.id.PasswordLogin);

        auth = FirebaseAuth.getInstance();

        tvPaciente.setOnClickListener(v -> selectPaciente());
        tvMedico.setOnClickListener(v -> selectMedico());

        selecionarTipoLogin("EMAIL");
        configurarEmailMode();
        selectMedico();

        db = FirebaseFirestore.getInstance();


        btnEmail.setOnClickListener(v -> {
            selecionarTipoLogin("EMAIL");
            configurarEmailMode();
        });

        btnTelefone.setOnClickListener(v -> {
            selecionarTipoLogin("TELEMÓVEL");
            configurarTelemovelMode();
        });

        findViewById(R.id.btnLogin).setOnClickListener(v -> processarLogin());

        findViewById(R.id.tvRegisterP).setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegistoActivity.class))
        );

        forgotPass.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);
            View dialogView = getLayoutInflater().inflate(R.layout.forgot_password, null);
            EditText emailBox = dialogView.findViewById(R.id.emailBox);
            builder.setView(dialogView);

            AlertDialog dialog = builder.create();

            //btn reset
            dialogView.findViewById(R.id.btnReset).setOnClickListener(view -> {

                String userEmail = emailBox.getText().toString().trim();


                if (TextUtils.isEmpty(userEmail) ||
                        !android.util.Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {

                    Toast.makeText(LoginActivity.this,
                            "Insira um email válido",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                auth.sendPasswordResetEmail(userEmail)
                        .addOnCompleteListener(task -> {

                            if (task.isSuccessful()) {
                                Toast.makeText(LoginActivity.this,
                                        "Verifique o seu email para redefinir a password",
                                        Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            } else {
                                Toast.makeText(LoginActivity.this,
                                        "Erro ao enviar email de recuperação",
                                        Toast.LENGTH_SHORT).show();
                            }
                        });
            });

            // btn cancelar
            dialogView.findViewById(R.id.btnCancel).setOnClickListener(view -> dialog.dismiss());

            if (dialog.getWindow() != null) {
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }

            dialog.show();
        });
    }

    private void selectMedico() {

        userType = "MEDICO";

        ImageViewBanner.setImageResource(R.drawable.doctor);
        bannerText.setText("");

        tvMedico.setTextColor(getColor(R.color.midnight_blue));
        tvPaciente.setTextColor(Color.parseColor("#C0C0C0"));

        // Médico só faz login com email
        selecionarTipoLogin("EMAIL");
        configurarEmailMode();

        btnTelefone.setVisibility(View.GONE);
        btnEmail.setVisibility(View.GONE);

        lineMedico.setVisibility(View.VISIBLE);
        linePaciente.setVisibility(View.GONE);
        forgotPass.setVisibility(View.GONE);
    }


    private void selectPaciente() {

        userType = "PACIENTE";

        ImageViewBanner.setImageResource(R.drawable.paciente);
        bannerText.setText("Encontra o médico\nideal para ti agora!");

        tvPaciente.setTextColor(getColor(R.color.midnight_blue));
        tvMedico.setTextColor(Color.parseColor("#C0C0C0"));
        btnTelefone.setVisibility(View.VISIBLE);
        btnEmail.setVisibility(View.VISIBLE);
        linePaciente.setVisibility(View.VISIBLE);
        lineMedico.setVisibility(View.GONE);
        forgotPass.setVisibility(View.VISIBLE);

    }

    private void configurarEmailMode() {
        layoutIdentifier.setHint("Email");
        etIdentifier.setHint("Email");
        etIdentifier.setText("");
        etIdentifier.setInputType(InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        layoutPassword.setVisibility(View.VISIBLE);
        forgotPass.setVisibility(View.VISIBLE);

    }

    private void configurarTelemovelMode() {
        layoutIdentifier.setHint("Telemóvel");
        etIdentifier.setHint("Telemóvel (XXXXXXXXX)");
        etIdentifier.setText("");
        etPassword.setText("");
        etIdentifier.setInputType(InputType.TYPE_CLASS_PHONE);
        layoutPassword.setVisibility(View.GONE);
        forgotPass.setVisibility(View.GONE);
    }


    private void processarLogin() {
        String identifier = etIdentifier.getText().toString().trim();

        if (TipoLogin.equals("EMAIL")) {

            String password = etPassword.getText().toString();

            if (identifier.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Preencha email e password", Toast.LENGTH_SHORT).show();
                return;
            }


            if(userType.equals("MEDICO")) {
                verificarSeMedico(identifier, password);

            } else {
                verificarSePaciente(identifier, password);
            }

        } else {

            if (identifier.isEmpty()) {
                Toast.makeText(this, "Insira o número de telemóvel", Toast.LENGTH_SHORT).show();
                return;
            }

//            if (!identifier.startsWith("+")) {
//                identifier = "+351" + identifier;
//            }

            if (userType.equals("MEDICO")) {
                verificarTelemovelMedico(identifier);
            } else {
                verificarTelemovelPaciente(identifier);
            }

        }
    }


    private void selecionarTipoLogin(String login) {
        TipoLogin = login;

        int ativo = Color.parseColor("#6495ED");
        int inativo = Color.parseColor("#CCCCCC");

        if (login.equals("EMAIL")) {
            btnEmail.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnEmail.setTextColor(Color.WHITE);

            btnTelefone.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnTelefone.setTextColor(Color.BLACK);
        } else {
            btnTelefone.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnTelefone.setTextColor(Color.WHITE);

            btnEmail.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnEmail.setTextColor(Color.BLACK);
            forgotPass.setVisibility(View.GONE);
        }
    }


    private void signInWithEmailPassword(String email, String password) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) iniciarMainMenu();
                    else
                        Toast.makeText(this,
                                "Erro: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                });
    }

    private void enviarCodigo(String phoneNumber) {

        if (!phoneNumber.startsWith("+")) {
            phoneNumber = "+351" + phoneNumber;
            }

        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(auth)
                .setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(this)
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                    @Override
                    public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                        signInWithCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Toast.makeText(LoginActivity.this,
                                "Falha: " + e.getMessage(), Toast.LENGTH_SHORT).show();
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


    private void pedirCodigoOTP() {
        EditText codigoOtp = new EditText(this);
        codigoOtp.setHint("Insira o código OTP");

        new AlertDialog.Builder(this)
                .setTitle("Verificação do telemóvel")
                .setMessage("Insira o código que recebeu por SMS")
                .setView(codigoOtp)
                .setPositiveButton("Verificar", (dialog, which) -> {
                    String codigo = codigoOtp.getText().toString().trim();
                    if (codigo.isEmpty()) {
                        Toast.makeText(this, "Código inválido", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    PhoneAuthCredential credential =
                            PhoneAuthProvider.getCredential(verificationId, codigo);
                    signInWithCredential(credential);
                })
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void signInWithCredential(PhoneAuthCredential credential) {
        auth.signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) iniciarMainMenu();
                    else
                        Toast.makeText(this,
                                "Erro ao fazer login: " + task.getException().getMessage(),
                                Toast.LENGTH_SHORT).show();
                });
    }

    private void iniciarMainMenu() {
        Toast.makeText(this, "Login efetuado com sucesso!", Toast.LENGTH_SHORT).show();

        if (userType.equals("MEDICO")) {
            startActivity(new Intent(LoginActivity.this, MenuMedicoActivity.class));
        } else {
            startActivity(new Intent(LoginActivity.this, MenuPacienteActivity.class));
        }

        finish();
    }


    private void verificarSeMedico(String email, String password) {

        db.collection("Medico")
                .whereEqualTo("email", email)
                .get()
                .addOnSuccessListener(query -> {

                    if (query.isEmpty()) {
                        Toast.makeText(this,
                                "Este email não pertence a um Médico.",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    String idMedico = query.getDocuments().get(0).getId();
                    String nome = query.getDocuments().get(0).getString("nome");

                    android.util.Log.d("LOGIN", "MEDICO ENCONTRADO → ID = " + idMedico);

                    SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();

                    editor.putString("tipo", "MEDICO");
                    editor.putString("idUser", idMedico);
                    editor.putString("nome", nome);
                    editor.putString("email", email);
                    editor.apply();

                    // Agora sim faz login
                    signInWithEmailPassword(email, password);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Erro ao verificar tipo de utilizador", Toast.LENGTH_SHORT).show()
                );
    }


    private void verificarSePaciente(String email, String password) {

        db.collection("Utilizadores")
                .whereEqualTo("email", email)
                .get()
                .addOnSuccessListener(query -> {

                    if (query.isEmpty()) {
                        Toast.makeText(this,
                                "Este email não pertence a um Paciente.",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    // --- PEGAR OS DADOS DO PACIENTE ---
                    String idPaciente = query.getDocuments().get(0).getId();
                    String nome = query.getDocuments().get(0).getString("nome");

                    android.util.Log.d("LOGIN", "PACIENTE ENCONTRADO → ID = " + idPaciente);

                    // --- GUARDAR NAS SHAREDPREFERENCES ---
                    SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();

                    editor.putString("tipo", "PACIENTE");
                    editor.putString("idUser", idPaciente);
                    editor.putString("email", email);
                    editor.putString("nome", nome);

                    editor.apply();

                    // Agora faz login
                    signInWithEmailPassword(email, password);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Erro ao verificar tipo de utilizador", Toast.LENGTH_SHORT).show()
                );
    }



    private void verificarTelemovelMedico(String telemovel) {

        db.collection("Medico")
                .whereEqualTo("telefone", telemovel)
                .get()
                .addOnSuccessListener(query -> {

                    if (query.isEmpty()) {
                        Toast.makeText(this,
                                "Este número não pertence a um MÉDICO. Não pode usar login de Médico.",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    String idMedico = query.getDocuments().get(0).getId();
                    String nome = query.getDocuments().get(0).getString("nome");

                    android.util.Log.d("LOGIN", "MEDICO ENCONTRADO → ID = " + idMedico);

                    SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();

                    editor.putString("tipo", "MEDICO");
                    editor.putString("idUser", idMedico);
                    editor.putString("nome", nome);
                    editor.putString("telemovel", telemovel);
                    editor.apply();

                    enviarCodigo(telemovel);
                })
                .addOnFailureListener(e ->
                        android.util.Log.e("LOGIN", "Erro Firestore: " + e.getMessage())
                );
    }

    private void verificarTelemovelPaciente(String telemovel) {

        db.collection("Utilizadores")
                .whereEqualTo("telemovel", telemovel)
                .get()
                .addOnSuccessListener(query -> {

                    if (query.isEmpty()) {
                        Toast.makeText(this,
                                "Este número não pertence a um Paciente.",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    String idPaciente = query.getDocuments().get(0).getId();
                    String nome = query.getDocuments().get(0).getString("nome");

                    android.util.Log.d("LOGIN", "PACIENTE ENCONTRADO → ID = " + idPaciente);

                    SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();

                    editor.putString("tipo", "PACIENTE");
                    editor.putString("idUser", idPaciente);
                    editor.putString("nome", nome);
                    editor.putString("telemovel", telemovel);
                    editor.apply();

                    enviarCodigo(telemovel);
                })
                .addOnFailureListener(e ->
                        android.util.Log.e("LOGIN", "Erro Firestore: " + e.getMessage())
                );
    }
}
