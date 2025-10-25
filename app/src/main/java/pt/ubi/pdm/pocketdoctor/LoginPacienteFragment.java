// java
package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;

public class LoginPacienteFragment extends Fragment {
    private Button btnLoginPaciente;
    private FrameLayout fragmentLoginPaciente;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login_paciente, container, false);

        btnLoginPaciente = view.findViewById(R.id.btnLoginPaciente);
        fragmentLoginPaciente = view.findViewById(R.id.fragmentLoginPaciente);

        btnLoginPaciente.setOnClickListener(v -> {
            // usa o FragmentManager filho pq o container está dentro deste fragmento
            getChildFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentLoginPaciente, new HomeFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}
