
package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.content.Intent;

public class LoginMedicoFragment extends Fragment {

    private Button btnLoginMedico;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login_medico, container, false);

        btnLoginMedico = view.findViewById(R.id.btnLoginMedico);


        btnLoginMedico.setOnClickListener(v -> {
            Intent intent = new Intent(requireActivity(), MainMenuActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
