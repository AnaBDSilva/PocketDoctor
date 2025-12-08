package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.ConsultsAdapter;
import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.database.UserDBHelper;
import pt.ubi.pdm.pocketdoctor.exame.CurrExamFragment;

public class InicioMedicoFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    TextView TVinicio;
    Button ButHoje;
    Button ButSemana;
    private RecyclerView recycler;
    private FirebaseFirestore db;
    private List<Consulta> consultas = new ArrayList<>();
    private InicioMedicoAdapter adapter;

    private String idUser; // AGORA STRING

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
        View view = inflater.inflate(R.layout.fragment_inicio_medico, container, false);

        TVinicio = view.findViewById(R.id.TVinicio);
        ButHoje = (Button) view.findViewById(R.id.BTHoje);
        ButSemana = (Button) view.findViewById(R.id.BTSemana);
        recycler = view.findViewById(R.id.recyclerHistorico);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        db = FirebaseFirestore.getInstance();

        FirebaseAuth auth = FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
            idUser = auth.getCurrentUser().getUid();
        } else {
            // Handle case where user is not logged in
            Toast.makeText(getContext(), "Erro: Utilizador não autenticado", Toast.LENGTH_SHORT).show();
            return view;
        }

        setWelcomeMessage();

        adapter = new InicioMedicoAdapter(consultas);
        recycler.setAdapter(adapter);

        carregarNomesHospitais();
        carregarConsultasHoje();

        ButHoje.setOnClickListener(v -> {
                carregarConsultasHoje();
        });

        ButSemana.setOnClickListener( v -> {
            carregarConsultasSemana();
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

    private void carregarConsultasHoje() {
        if (idUser == null) {
            android.util.Log.e("DEBUG_APP", "idUser is NULL. Cannot load consults.");
            return;
        }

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
                    adapter.updateList(consultas);

                });
    }

    private void carregarConsultasSemana() {
        if (idUser == null) return;

        // Lista dos dias da semana
        List<String> diasDaSemana = new ArrayList<>();

        LocalDate data = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

        // Loop para todos os dias da semana
        for (int i = 0; i < 7; i++) {
            diasDaSemana.add(data.format(formatter));
            data = data.plusDays(1);
        }

        db.collection("Consultas")
                .whereEqualTo("idMedico", idUser)
                .whereEqualTo("estado", "marcada")
                .whereIn("dataDia", diasDaSemana) // <--- THIS IS YOUR IDEA!
                .get()
                .addOnSuccessListener(query -> {
                    consultas.clear();

                    for (QueryDocumentSnapshot d : query) {
                        // 3. Manual Construction (Because of final variables)
                        Consulta c = d.toObject(Consulta.class);
                        consultas.add(c);
                    }

                    // Optional: Sort them so Monday appears before Tuesday
                    consultas.sort(Comparator.comparing(Consulta::getDataSozinhaFormatada));

                    if (consultas.isEmpty()) {
                        Toast.makeText(getContext(), "Sem consultas esta semana.", Toast.LENGTH_SHORT).show();
                    }

                    adapter.updateList(consultas);
                })
                .addOnFailureListener(e -> {
                    android.util.Log.e("DEBUG_WEEK", "Erro", e);
                });
    }

    private void carregarNomesHospitais() {
        // Queries the "Hospitais" collection (Check your Firestore for the exact name!)
        db.collection("Hospital")
                .get()
                .addOnSuccessListener(query -> {
                    Map<String, String> mapaHospitais = new HashMap<>();

                    for (QueryDocumentSnapshot d : query) {
                        // The document ID is usually the code (e.g., "h_castelo_branco_01")
                        String code = d.getId();

                        // The field inside usually has the pretty name
                        // Check your DB: is it "nome", "nomeHospital", or "name"?
                        String name = d.getString("nome");

                        if (name != null) {
                            mapaHospitais.put(code, name);
                        }
                    }

                    // Send the dictionary to the adapter
                    if (adapter != null) {
                        adapter.setNomesHospitais(mapaHospitais);
                    }
                })
                .addOnFailureListener(e -> android.util.Log.e("DEBUG_HOSP", "Erro ao buscar hospitais", e));
    }


}