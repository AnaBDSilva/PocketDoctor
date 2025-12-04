package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.database.UserDBHelper;
import pt.ubi.pdm.pocketdoctor.exame.CurrExamFragment;

public class InicioMedicoFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    TextView TVinicio;

    public InicioMedicoFragment() {
        // Required empty public constructor
    }

    public static InicioMedicoFragment newInstance(String userId) {
        InicioMedicoFragment fragment = new InicioMedicoFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USER_ID, userId );
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            userId = getArguments().getString(ARG_USER_ID);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_inicio_paciente, container, false);

        TVinicio = view.findViewById(R.id.TVinicio);

        setWelcomeMessage();

        return view;
    }


    //mudar do fragmento atual para o certo
    public void setCurrentFragment(Fragment fragment) {
        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }

    public void setWelcomeMessage(){
        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        UserDBHelper dbHelper = UserDBHelper.getInstance();

        if (user != null) {
            String currUser_id = user.getUid();

            dbHelper.getDoctor(currUser_id)
                    .observe(getViewLifecycleOwner(), doutor -> {
                        if (doutor != null) {
                            String welcomeMessage = "Bem-vindo!";
                            String name = doutor.getNome();

                            if (name != null && !name.isEmpty()) {
                                String firstName = name.split(" ")[0];
                                welcomeMessage = "Bem-vindo, Dr." + firstName + " !";
                            }
                            TVinicio.setText(welcomeMessage);
                        }
                    });
        }
    }
}