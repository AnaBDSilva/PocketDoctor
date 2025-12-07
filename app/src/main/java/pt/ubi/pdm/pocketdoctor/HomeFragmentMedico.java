package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.ConsultsAdapter;
import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.database.UserDBHelper;
import pt.ubi.pdm.pocketdoctor.exame.CurrExamFragment;

public class HomeFragmentMedico extends Fragment {

    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    TextView TVinicio;
    Button ButHoje;
    Button ButSemana;
    private RecyclerView recycler;
    private FirebaseFirestore db;

    private List<Consulta> consultas = new ArrayList<>();

    private String idUser; // AGORA STRING

    public HomeFragmentMedico() {
        // Required empty public constructor
    }

    public static HomeFragmentMedico newInstance(String userId) {
        HomeFragmentMedico fragment = new HomeFragmentMedico();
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
        View view = inflater.inflate(R.layout.fragment_home_medico, container, false);

        TVinicio = view.findViewById(R.id.TVinicio);
        ButHoje = (Button) view.findViewById(R.id.BTHoje);
        ButSemana = (Button) view.findViewById(R.id.BTSemana);
        recycler = view.findViewById(R.id.recyclerHistorico);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        db = FirebaseFirestore.getInstance();

        setWelcomeMessage();

        //later add a part that shows the neext consult if it exists
        //or nothing if there is nothing to show

        ButHoje.setOnClickListener(v -> {
                carregarConsultasHoje();
        });

        ButSemana.setOnClickListener( v -> {
            carregarConsultasSemana();
        });



        return view;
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

    private void carregarConsultasHoje() {
        //Data de hoje
        String todayString = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);

        db.collection("Consultas")
                .whereEqualTo("idMedico", idUser)
                .whereEqualTo("estado", "marcada")
                .whereEqualTo("dataDia", todayString)
                .get()
                .addOnSuccessListener(query -> {

                    consultas.clear();

                    for (QueryDocumentSnapshot d : query) {
                        Consulta c = d.toObject(Consulta.class);
                        consultas.add(c);
                    }

                    recycler.setAdapter(new ConsultsAdapter(requireContext(), true));

                });
    }

    private void carregarConsultasSemana() {
        LocalDate hoje = LocalDate.now();

        //Acha a data do Domingo da semana atual
        //Para isso, utilizamos TemporalAdjusters.previousOrSame

        String inicioSemana = hoje.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY)).format
                (DateTimeFormatter.ISO_LOCAL_DATE);

        String finalSemana = hoje.with(TemporalAdjusters.previousOrSame(DayOfWeek.SATURDAY)).format
                (DateTimeFormatter.ISO_LOCAL_DATE);

        db.collection("Consultas")
                .whereEqualTo("idMedico", idUser)
                .whereEqualTo("estado", "marcada")
                .whereGreaterThanOrEqualTo("dataDia", inicioSemana)
                .whereLessThanOrEqualTo("dataDia", finalSemana)
                .get()
                .addOnSuccessListener(query -> {
                    consultas.clear();

                    for (QueryDocumentSnapshot d: query) {
                        Consulta c  = d.toObject(Consulta.class);
                        consultas.add(c);
                    }
                    recycler.setAdapter(new ConsultsAdapter(requireContext(), true));
                });


    }
}