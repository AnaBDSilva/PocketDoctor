package pt.ubi.pdm.pocketdoctor.utilizador;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import pt.ubi.pdm.pocketdoctor.R;


public class LoginActivity extends AppCompatActivity {

    LinearLayout tabMedico, tabPaciente;
    TextView tvMedico, tvPaciente;
    View lineMedico, linePaciente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tabMedico = findViewById(R.id.tabMedico);
        tabPaciente = findViewById(R.id.tabPaciente);

        tvMedico = findViewById(R.id.tvMedico);
        tvPaciente = findViewById(R.id.tvPaciente);

        lineMedico = findViewById(R.id.lineMedico);
        linePaciente = findViewById(R.id.linePaciente);

        // Carrega o paciente por defeito
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.framelayout_login, new LoginMedicoFragment())
                .commit();

        tabPaciente.setOnClickListener(v -> selectPaciente());
        tabMedico.setOnClickListener(v -> selectMedico());

    }

    private void selectMedico() {
        // Mudar fragmento
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.framelayout_login, new LoginMedicoFragment())
                .commit();


        tvMedico.setTextColor(getColor(R.color.midnight_blue));
        tvPaciente.setTextColor(Color.parseColor("#C0C0C0"));

        lineMedico.setVisibility(View.VISIBLE);
        linePaciente.setVisibility(View.GONE);
    }

    private void selectPaciente() {
        // Mudar fragmento
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.framelayout_login, new LoginPacienteFragment())
                .commit();

        // UI
        tvPaciente.setTextColor(getColor(R.color.midnight_blue));
        tvMedico.setTextColor(Color.parseColor("#C0C0C0"));


        linePaciente.setVisibility(View.VISIBLE);
        lineMedico.setVisibility(View.GONE);
    }
}

