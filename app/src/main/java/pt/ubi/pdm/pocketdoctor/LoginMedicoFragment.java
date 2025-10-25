// java
package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;

public class LoginMedicoFragment extends Fragment {

    private Button btnLoginMedico;
    private FrameLayout framelayoutLoginMedico;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login_medico, container, false);

        btnLoginMedico = view.findViewById(R.id.btnLoginMedico);
        framelayoutLoginMedico = view.findViewById(R.id.fragmentLoginMedico);

        btnLoginMedico.setOnClickListener(v -> {
            // usa o FragmentManager filho pq o container está dentro deste fragmento
            getChildFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentLoginMedico, new HomeFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}
