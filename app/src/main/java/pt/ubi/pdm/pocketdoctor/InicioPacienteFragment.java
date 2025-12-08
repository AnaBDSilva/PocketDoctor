package pt.ubi.pdm.pocketdoctor;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.exame.CurrExamFragment;
import pt.ubi.pdm.pocketdoctor.database.UserDBHelper;
import pt.ubi.pdm.pocketdoctor.medicamento.CurrMedsFragment;

public class InicioPacienteFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    TextView TVinicio;
    Button BTconsult;
    Button BTexam;
    Button BTmedicine;

    public InicioPacienteFragment() {
        // Required empty public constructor
    }

    public static InicioPacienteFragment newInstance(String userId) {
        InicioPacienteFragment fragment = new InicioPacienteFragment();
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
        BTconsult = (Button) view.findViewById(R.id.BTconsult);
        BTexam = (Button) view.findViewById(R.id.BTexam);
        BTmedicine = (Button) view.findViewById(R.id.BTmedicine);

        setWelcomeMessage();

        //later add a part that shows the neext consult if it exists
        //or nothing if there is nothing to show

        BTconsult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setCurrentFragment(CurrConsultFragment.newInstance(userId));
            }
        });

        BTexam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setCurrentFragment(CurrExamFragment.newInstance(userId));
            }
        });

        BTmedicine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setCurrentFragment(new CurrMedsFragment());
            }
        });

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

            dbHelper.getPacient(currUser_id)
                    .observe(getViewLifecycleOwner(), paciente -> {
                        if (paciente != null) {
                            String welcomeMessage = "Bem-vindo!";
                            String name = paciente.getNome();

                            if (name != null && !name.isEmpty()) {
                                String firstName = name.split(" ")[0];
                                welcomeMessage = "Olá, " + firstName + " !";
                            }
                            TVinicio.setText(welcomeMessage);
                        }
                    });
        }
    }
}