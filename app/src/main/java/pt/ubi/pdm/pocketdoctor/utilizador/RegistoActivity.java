package pt.ubi.pdm.pocketdoctor.utilizador;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import pt.ubi.pdm.pocketdoctor.R;

public class RegistoActivity extends AppCompatActivity {

    private static final String TAG = "RegistoActivity";
    private MaterialButton btnMasculino, btnFeminino;
    private String sexoSelecionado = "";

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    private String verificationId;


    private TextInputEditText editTextNome, editTextIdade, editTextData, editTextUtente,
            editTextMorada, editTextCodigoPostal, editTextDistrito, editTextCidade,
            editTextTelemovel, editTextPassword, editTextConfirmarPassword, editTextEmail;

    private Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registo);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        btn = findViewById(R.id.button);


        btnMasculino = findViewById(R.id.btnMasculino);
        btnFeminino = findViewById(R.id.btnFeminino);

        editTextNome = findViewById(R.id.editTextNome);
        editTextUtente = findViewById(R.id.editTextUtente);
        editTextIdade = findViewById(R.id.editTextIdade);
        editTextData = findViewById(R.id.editTextData);
        editTextMorada = findViewById(R.id.editTextMorada);
        editTextCodigoPostal = findViewById(R.id.editTextCodigoPostal);
        editTextDistrito = findViewById(R.id.editTextDistrito);
        editTextCidade = findViewById(R.id.editTextCidade);
        editTextTelemovel = findViewById(R.id.editTextTelemovel);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmarPassword = findViewById(R.id.editTextConfirmarPassword);
        editTextEmail = findViewById(R.id.editTextEmail);

        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                checkIfUserExists(); // Inicia o processo de validação e escolha do método de registo
            }
        });

        if (btnMasculino == null || btnFeminino == null) {
            Log.e(TAG, "Um dos botões é null! Verifica os ids no layout.");
            Toast.makeText(this, "Erro: btn null (ver log)", Toast.LENGTH_LONG).show();
            return;
        }


        aplicarEstadoInicial();

        btnMasculino.setOnClickListener(v -> {
            Log.d(TAG, "Masculino clicado");
            Toast.makeText(this, "Masculino", Toast.LENGTH_SHORT).show();
            selecionarSexo("Masculino");
        });

        btnFeminino.setOnClickListener(v -> {
            Log.d(TAG, "Feminino clicado");
            Toast.makeText(this, "Feminino", Toast.LENGTH_SHORT).show();
            selecionarSexo("Feminino");
        });
    }

    private void aplicarEstadoInicial() {
        int inativo = ContextCompat.getColor(this, android.R.color.darker_gray);
        btnMasculino.setBackgroundTintList(ColorStateList.valueOf(inativo));
        btnMasculino.setTextColor(ContextCompat.getColor(this, android.R.color.black));

        btnFeminino.setBackgroundTintList(ColorStateList.valueOf(inativo));
        btnFeminino.setTextColor(ContextCompat.getColor(this, android.R.color.black));
    }

    private void selecionarSexo(String sexo) {
        sexoSelecionado = sexo;
        int ativo = Color.parseColor("#6495ED");
        int inativo = Color.parseColor("#CCCCCC");

        if ("Masculino".equals(sexo)) {
            btnMasculino.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnMasculino.setTextColor(ContextCompat.getColor(this, android.R.color.white));

            btnFeminino.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnFeminino.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            sexoSelecionado = "Masculino";
        } else {
            btnFeminino.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnFeminino.setTextColor(ContextCompat.getColor(this, android.R.color.white));

            btnMasculino.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnMasculino.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            sexoSelecionado = "Feminino";
        }

        Log.d(TAG, "sexo selecionado: " + sexoSelecionado);
    }

    private void checkIfUserExists() {
        String nome = editTextNome.getText().toString().trim();
        String n_utente = editTextUtente.getText().toString().trim();
        String telemovel = editTextTelemovel.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String pass = editTextPassword.getText().toString(); // Não usar trim em passwords
        String confirmarPass = editTextConfirmarPassword.getText().toString(); // Não usar trim em passwords

        // Adiciona prefixo de país se faltar
        if (!telemovel.startsWith("+")) {
            telemovel = "+351" + telemovel;
        }

        // Validações básicas e de Palavra-Passe
        if (TextUtils.isEmpty(nome) || TextUtils.isEmpty(n_utente) || TextUtils.isEmpty(telemovel) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Preencha todos os campos obrigatórios.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(pass) || pass.length() < 6) {
            Toast.makeText(this, "A Palavra-Passe deve ter pelo menos 6 caracteres.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(confirmarPass)) {
            Toast.makeText(this, "As palavras-passe não coincidem.", Toast.LENGTH_SHORT).show();
            return;
        }

        String finalTelemovel = telemovel;

        // 1. Verifica se o nome já existe (Firestore)
        db.collection("Utilizadores")
                .whereEqualTo("nome", nome)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && !task.getResult().isEmpty()) {
                        Toast.makeText(this, "O nome já existe.", Toast.LENGTH_SHORT).show();
                    } else {
                        // 2. Verifica se o número de utente já existe (Firestore)
                        db.collection("Utilizadores")
                                .whereEqualTo("n_utente", n_utente)
                                .get()
                                .addOnSuccessListener(utenteTask -> {
                                    if (!utenteTask.isEmpty()) {
                                        Toast.makeText(this, "Número de utente já existe.", Toast.LENGTH_SHORT).show();
                                    } else {
                                        // 3. Verifica se o telemóvel já existe (Firestore)
                                        db.collection("Utilizadores")
                                                .whereEqualTo("telemovel", finalTelemovel)
                                                .get()
                                                .addOnSuccessListener(telTask -> {
                                                    if (!telTask.isEmpty()) {
                                                        Toast.makeText(this, "Número de telemóvel já registado.", Toast.LENGTH_SHORT).show();
                                                    } else {
                                                        // TUDO OK: Prossegue para a escolha do método de autenticação
                                                        promptRegistrationChoice(email, pass, finalTelemovel);
                                                    }
                                                })
                                                .addOnFailureListener(e -> {
                                                    Toast.makeText(this, "Erro ao verificar telemóvel: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                                });
                                    }
                                })
                                .addOnFailureListener(e -> {
                                    Toast.makeText(this, "Erro ao verificar utente: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                });
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Erro ao verificar nome: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void promptRegistrationChoice(String email, String password, String telemovel) {
        final CharSequence[] options = {"Registar com Email e Palavra-Passe", "Registar com Telemóvel (via SMS/OTP)"};

        new AlertDialog.Builder(this)
                .setTitle("Escolha o Método de Autenticação Principal")
                .setItems(options, (dialog, item) -> {
                    if (item == 0) {
                        // Opção 1: Email e Palavra-Passe estática
                        Registar_utilizador_email(email, password);
                    } else if (item == 1) {
                        // Opção 2: Telemóvel (OTP)
                        Registar_utilizador_otp(telemovel);
                    }
                })
                .setCancelable(false)
                .show();
    }

    private void Registar_utilizador_email(String email, String password) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Sucesso: Conta de autenticação criada.
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            saveUserData(user.getUid());
                        }
                    } else {
                        // Falha (email já em uso, password fraca, etc.)
                        String errorMessage = "Falha no registo. Verifique o email/password.";
                        if (task.getException() != null) {
                            errorMessage = "Erro no Registo: " + task.getException().getMessage();
                        }
                        Toast.makeText(RegistoActivity.this,
                                errorMessage,
                                Toast.LENGTH_LONG).show();
                    }
                });
    }


    private void Registar_utilizador_otp(String telemovel) {
        if (TextUtils.isEmpty(telemovel)) {
            Toast.makeText(this, "Número de telemóvel requerido", Toast.LENGTH_SHORT).show();
            return;
        }

        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(mAuth)
                .setPhoneNumber(telemovel)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(this)
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                        // Autodetecção bem sucedida
                        mAuth.signInWithCredential(credential)
                                .addOnCompleteListener(RegistoActivity.this, task -> {
                                    if (task.isSuccessful()) {
                                        FirebaseUser user = mAuth.getCurrentUser();
                                        if (user != null) {
                                            saveUserData(user.getUid());
                                        }
                                    } else {
                                        Toast.makeText(RegistoActivity.this,
                                                "Falha no login automático: " + task.getException().getMessage(),
                                                Toast.LENGTH_LONG).show();
                                    }
                                });
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        Toast.makeText(RegistoActivity.this, "Falha verificação: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }

                    @Override
                    public void onCodeSent(@NonNull String verId,
                                           @NonNull PhoneAuthProvider.ForceResendingToken token) {
                        super.onCodeSent(verId, token);
                        verificationId = verId;
                        promptUserForOTP();
                    }
                })
                .build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private void promptUserForOTP() {
        EditText input = new EditText(this);
        input.setHint("Insira o OTP");

        new AlertDialog.Builder(this)
                .setTitle("Verificação do telemóvel")
                .setView(input)
                .setPositiveButton("Verificar", (dialog, which) -> {
                    String code = input.getText().toString().trim();
                    PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verificationId, code);
                    signInWithPhoneAuthCredential(credential);
                })
                .setCancelable(false)
                .show();
    }

    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            // Se registou por OTP, o utilizador está logado.
                            saveUserData(user.getUid());
                        }
                    } else {
                        Toast.makeText(this,
                                "Falha na autenticação: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void saveUserData(String userId) {
        // NOTA: Esta lógica para gerar um ID sequencial ('nextId') tem problemas de concorrência.
        // É recomendado usar apenas o UID do Firebase ('userId') como identificador principal.
        db.collection("Utilizadores")
                .orderBy("id", Query.Direction.DESCENDING)
                .limit(1)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    int nextId = 1;

                    if (!queryDocumentSnapshots.isEmpty()) {
                        DocumentSnapshot lastUser = queryDocumentSnapshots.getDocuments().get(0);
                        Long lastId = lastUser.getLong("id");
                        if (lastId != null) {
                            nextId = lastId.intValue() + 1;
                        }
                    }

                    Map<String, Object> userData = new HashMap<>();
                    userData.put("id", nextId);
                    userData.put("nome", editTextNome.getText().toString().trim());
                    userData.put("telemovel", editTextTelemovel.getText().toString().trim());
                    userData.put("sexo", sexoSelecionado);
                    userData.put("idade", editTextIdade.getText().toString().trim());
                    userData.put("utente", editTextUtente.getText().toString().trim());
                    userData.put("morada", editTextMorada.getText().toString().trim());
                    userData.put("codigo_postal", editTextCodigoPostal.getText().toString().trim());
                    userData.put("distrito", editTextDistrito.getText().toString().trim());
                    userData.put("cidade", editTextCidade.getText().toString().trim());
                    userData.put("email", editTextEmail.getText().toString().trim());
                    userData.put("data_nascimento", editTextData.getText().toString().trim());

                    db.collection("Utilizadores")
                            .document(userId) // Usa o UID do Firebase como ID do documento
                            .set(userData)
                            .addOnSuccessListener(aVoid -> {
                                Toast.makeText(this, "Registo bem sucedido!", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(this, Menu.class));
                                finish();
                            })
                            .addOnFailureListener(e ->
                                    Toast.makeText(this, "Falha ao salvar dados: " + e.getMessage(), Toast.LENGTH_LONG).show()
                            );
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Erro ao gerar ID: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
    }

}