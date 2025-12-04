package pt.ubi.pdm.pocketdoctor.utilizador;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import pt.ubi.pdm.pocketdoctor.InicioMedicoFragment;
import pt.ubi.pdm.pocketdoctor.InicioPacienteFragment;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.PrescreverMedsExamsFragment;
import pt.ubi.pdm.pocketdoctor.historico.HistoryMedicoFragment;
import pt.ubi.pdm.pocketdoctor.historico.HistoryPacienteFragment;

public class MenuMedicoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_paciente);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        //selecionar o fragmento atual
        setCurrentFragment(new InicioPacienteFragment());

        //evitar a nav bar ficar com demasiado espaço
        ViewCompat.setOnApplyWindowInsetsListener(bottomNavigationView, (v, insets) -> {
            v.setPadding(0, 0, 0, 0);
            return insets;
        });

        //dependendo do item selecionar o fragmento certo
        bottomNavigationView.setOnItemSelectedListener(menuItem -> {
            int itemId = menuItem.getItemId();
            if (itemId == R.id.home) {
                setCurrentFragment(new InicioMedicoFragment());
            } else if (itemId == R.id.profile) {
                setCurrentFragment(new ProfileFragment());
            } else if (itemId == R.id.marcarConsult) {
                setCurrentFragment(new PrescreverMedsExamsFragment());
            } else if (itemId == R.id.history) {
                setCurrentFragment(new HistoryMedicoFragment());
            }
            return true;
        });
    }

    //mudar do fragmento atual para o certo
    private void setCurrentFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}