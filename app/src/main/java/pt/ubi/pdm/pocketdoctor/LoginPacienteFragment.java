package pt.ubi.pdm.pocketdoctor;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

public class LoginPacienteFragment extends Fragment {

    private Button btnLoginPaciente;
    private TextView tvRegisterP;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login_paciente, container, false);

        btnLoginPaciente = view.findViewById(R.id.btnLoginPaciente);
        tvRegisterP= view.findViewById(R.id.tvRegisterP);

        btnLoginPaciente.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), MainMenuActivity.class);
            startActivity(intent);
        });

        tvRegisterP.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), RegistoActivity.class);
            startActivity(intent);
        });


        return view;
    }
}
