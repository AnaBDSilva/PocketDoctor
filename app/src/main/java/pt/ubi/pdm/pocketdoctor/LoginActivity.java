// java
package pt.ubi.pdm.pocketdoctor;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.res.ColorStateList;
import android.widget.FrameLayout;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentContainerView;

public class LoginActivity extends AppCompatActivity {
    private Button btnMedico, btnPaciente;
    private FrameLayout framelayoutLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnMedico = findViewById(R.id.btnMedico);
        btnPaciente = findViewById(R.id.btnPaciente);
        framelayoutLogin = findViewById(R.id.framelayout_login);
        FragmentManager fragmentManager = getSupportFragmentManager();
        SelecionarBotao(null);//não é selecionado nenhum botão

        btnMedico.setOnClickListener(v -> {
            SelecionarBotao(btnMedico);
            fragmentManager.beginTransaction()
                    .replace(R.id.framelayout_login, LoginMedicoFragment.class, null)
                    .setReorderingAllowed(true)
                    .addToBackStack(null)
                    .commit();
        });

        btnPaciente.setOnClickListener(v -> {
            SelecionarBotao(btnPaciente);
            fragmentManager.beginTransaction()
                    .replace(R.id.framelayout_login, LoginPacienteFragment.class, null)
                    .setReorderingAllowed(true)
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void SelecionarBotao(Button selecionado) {

        int corInativo =Color.parseColor("#C0C0C0");
        int corAtivo = Color.parseColor("#6495ED");
        int textoAtivado= Color.parseColor("#FFFFFF");
        int textoInativado= Color.parseColor("#FFFFFF");


        if(selecionado==btnMedico){
            btnMedico.setBackgroundTintList(ColorStateList.valueOf(corAtivo));
            btnMedico.setTextColor(textoAtivado);

            btnPaciente.setBackgroundTintList(ColorStateList.valueOf(corInativo));
            btnPaciente.setTextColor(textoInativado);

        }else if(selecionado == btnPaciente){
            btnPaciente.setBackgroundTintList(ColorStateList.valueOf(corAtivo));
            btnPaciente.setTextColor(textoAtivado);

            btnMedico.setBackgroundTintList(ColorStateList.valueOf(corInativo));
            btnMedico.setTextColor(textoInativado);


            }else{//caso em que nenhum botao seja selecionado

            btnMedico.setBackgroundTintList(ColorStateList.valueOf(corInativo));
            btnMedico.setTextColor(textoAtivado);
            btnPaciente.setBackgroundTintList(ColorStateList.valueOf(corInativo));
            btnPaciente.setTextColor(textoInativado);

        }
    }
}
