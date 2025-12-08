package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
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

import pt.ubi.pdm.pocketdoctor.consulta.PrescreverMedsExamsFragment;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.ConsultsAdapter;
import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.database.UserDBHelper;
import pt.ubi.pdm.pocketdoctor.exame.CurrExamFragment;

public class InicioMedicoFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    TextView TVinicio, TVmsgVazia;
    Button ButHoje;
    Button ButSemana;
    private RecyclerView recycler;
    private FirebaseFirestore db;
    private List<Consulta> consultas = new ArrayList<>();
    private InicioMedicoAdapter adapter;
    private static final String PREFS_NAME = "ConsultPrefs";
    private static final String KEY_ACTIVE_CONSULT = "active_consult_id";
    private LinearLayout LLemptyState;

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
        LLemptyState = view.findViewById(R.id.LLemptyState);
        db = FirebaseFirestore.getInstance();
        TVmsgVazia = view.findViewById(R.id.TVmsgVazia);

        FirebaseAuth auth = FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
            idUser = auth.getCurrentUser().getUid();
        } else {
            // Handle case where user is not logged in
            Toast.makeText(getContext(), "Erro: Utilizador não autenticado", Toast.LENGTH_SHORT).show();
            return view;
        }

        setWelcomeMessage();

        adapter = new InicioMedicoAdapter(consultas, new InicioMedicoAdapter.OnConsultClickListener() {
            @Override
            public void onBtnClick (Consulta consulta) {

                android.content.SharedPreferences prefs = requireActivity().getSharedPreferences(PREFS_NAME, android.content.Context.MODE_PRIVATE);
                String activeConsultId = prefs.getString(KEY_ACTIVE_CONSULT, null);

                if (activeConsultId != null) {

                    if (activeConsultId.equals(consulta.getId())){
                        navigateToConsultFragment(consulta);
                    } else {
                        Toast.makeText(getContext(),
                                "Erro: Tem uma consulta a decorrer! Termine-a primeiro.",
                                Toast.LENGTH_LONG).show();
                    }
                }
                Toast.makeText(getContext(), "A iniciar consulta...", Toast.LENGTH_SHORT).show();
                db.collection("Consultas").document(consulta.getId())
                        .update("estado", "decorrer")
                        .addOnSuccessListener(aVoid -> {

                            // A. Save preference (Lock the doctor)
                            prefs.edit().putString("active_consult_id", consulta.getId()).apply();

                            // B. Navigate to the next screen
                            navigateToConsultFragment(consulta);
                        })
                        .addOnFailureListener(e -> {
                            // 4. Handle Error
                            Toast.makeText(getContext(), "Erro ao iniciar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }

        });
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

        adapter.setTodayMode(true);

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
                    atualizarEstadoLista(true);

                });
    }

    private void carregarConsultasSemana() {
        if (idUser == null) return;

        adapter.setTodayMode(false);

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
                        Consulta c = d.toObject(Consulta.class);
                        consultas.add(c);
                    }

                    // Sort para as consultas de Segunda aparecerem antes de Terça por ex
                    // Não faz sort pelas horas
                    consultas.sort(Comparator.comparing(Consulta::getDataSozinhaFormatada));

                    if (consultas.isEmpty()) {
                        Toast.makeText(getContext(), "Sem consultas esta semana.", Toast.LENGTH_SHORT).show();
                    }

                    adapter.updateList(consultas);
                    atualizarEstadoLista(false);
                })
                .addOnFailureListener(e -> {
                    android.util.Log.e("DEBUG_WEEK", "Erro", e);
                });
    }

    private void carregarNomesHospitais() {
        db.collection("Hospital")
                .get()
                .addOnSuccessListener(query -> {
                    Map<String, String> mapaHospitais = new HashMap<>();

                    for (QueryDocumentSnapshot d : query) {
                        String code = d.getId();

                        String name = d.getString("nome");

                        if (name != null) {
                            mapaHospitais.put(code, name);
                        }
                    }

                    // Envia dicionário para o adapter
                    if (adapter != null) {
                        adapter.setNomesHospitais(mapaHospitais);
                    }
                })
                .addOnFailureListener(e -> android.util.Log.e("DEBUG_HOSP", "Erro ao buscar hospitais", e));
    }

    private void navigateToConsultFragment(Consulta consulta) {
        Fragment prescreverMedsExamsFragment = new PrescreverMedsExamsFragment(); // Or whatever your fragment is named

        Bundle args = new Bundle();
        args.putString("item_id", consulta.getId());
        prescreverMedsExamsFragment.setArguments(args);

        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, prescreverMedsExamsFragment)
                .addToBackStack(null)
                .commit();
    }

    private void atualizarEstadoLista(boolean isHoje) {
        if (consultas == null || consultas.isEmpty()) {
            recycler.setVisibility(View.GONE);
            LLemptyState.setVisibility(View.VISIBLE);

            if (isHoje) {
                TVmsgVazia.setText("Não existem consultas\nagendadas para hoje.");
            } else {
                TVmsgVazia.setText("Não existem consultas\nagendadas para esta semana.");
            }

        } else {
            recycler.setVisibility(View.VISIBLE);
            LLemptyState.setVisibility(View.GONE);
        }
    }

}