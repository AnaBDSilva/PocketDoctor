
package pt.ubi.pdm.pocketdoctor.utilizador;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.content.Intent;
import android.widget.TextView;

import pt.ubi.pdm.pocketdoctor.R;

public class LoginMedicoFragment extends Fragment {

    private Button btnLoginMedico;
    private TextView tvRegisterM, tvForgotPasswordM;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login_medico, container, false);

        btnLoginMedico = view.findViewById(R.id.btnLoginMedico);
        tvRegisterM=view.findViewById(R.id.tvRegisterM);
        tvForgotPasswordM=view.findViewById(R.id.forgotPassM);

        btnLoginMedico.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), MainMenuActivity.class);
            startActivity(intent);
        });
        tvRegisterM.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), RegistoActivity.class);
            startActivity(intent);
        });



        return view;
    }
}
