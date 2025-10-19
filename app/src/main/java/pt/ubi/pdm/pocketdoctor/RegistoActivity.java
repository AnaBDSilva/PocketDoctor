package pt.ubi.pdm.pocketdoctor;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.button.MaterialButton;

public class RegistoActivity extends AppCompatActivity {

    private static final String TAG = "RegistoActivity";
    private MaterialButton btnMasculino, btnFeminino;
    private String generoSelecionado = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registo);

        // encontra as views como MaterialButton
        btnMasculino = findViewById(R.id.btnMasculino);
        btnFeminino = findViewById(R.id.btnFeminino);

        if (btnMasculino == null || btnFeminino == null) {
            Log.e(TAG, "Um dos botões é null! Verifica os ids no layout.");
            Toast.makeText(this, "Erro: btn null (ver log)", Toast.LENGTH_LONG).show();
            return;
        }


        aplicarEstadoInicial();

        btnMasculino.setOnClickListener(v -> {
            Log.d(TAG, "Masculino clicado");
            Toast.makeText(this, "Masculino clicado", Toast.LENGTH_SHORT).show();
            selecionarGenero("Masculino");
        });

        btnFeminino.setOnClickListener(v -> {
            Log.d(TAG, "Feminino clicado");
            Toast.makeText(this, "Feminino clicado", Toast.LENGTH_SHORT).show();
            selecionarGenero("Feminino");
        });
    }

    private void aplicarEstadoInicial() {
        int inativo = ContextCompat.getColor(this, android.R.color.darker_gray);
        btnMasculino.setBackgroundTintList(ColorStateList.valueOf(inativo));
        btnMasculino.setTextColor(ContextCompat.getColor(this, android.R.color.black));

        btnFeminino.setBackgroundTintList(ColorStateList.valueOf(inativo));
        btnFeminino.setTextColor(ContextCompat.getColor(this, android.R.color.black));
    }

    private void selecionarGenero(String genero) {
        generoSelecionado = genero;
        int ativo = Color.parseColor("#4CAF50");
        int inativo = Color.parseColor("#CCCCCC");

        if ("Masculino".equals(genero)) {
            btnMasculino.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnMasculino.setTextColor(ContextCompat.getColor(this, android.R.color.white));

            btnFeminino.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnFeminino.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            generoSelecionado = "Masculino";
        } else {
            btnFeminino.setBackgroundTintList(ColorStateList.valueOf(ativo));
            btnFeminino.setTextColor(ContextCompat.getColor(this, android.R.color.white));

            btnMasculino.setBackgroundTintList(ColorStateList.valueOf(inativo));
            btnMasculino.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            generoSelecionado = "Feminino";
        }

        Log.d(TAG, "Genero selecionado: " + generoSelecionado);
    }
}
