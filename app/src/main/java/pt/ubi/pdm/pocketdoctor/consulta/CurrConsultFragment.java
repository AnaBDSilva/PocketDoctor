package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Date;

import pt.ubi.pdm.pocketdoctor.HomeFragment;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.database.AllUserConsultsLiveData;
import pt.ubi.pdm.pocketdoctor.consulta.database.ConsultDBHelper;
import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;
import pt.ubi.pdm.pocketdoctor.utilizador.database.UserDBHelper;

public class CurrConsultFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    private RecyclerView RVconsult;
    private ConsultsAdapter CAadapter;
    private ArrayList<Consulta> consults = new ArrayList<>();

    public CurrConsultFragment() {
    }

    public static CurrConsultFragment newInstance(String userId) {
        CurrConsultFragment fragment = new CurrConsultFragment();
        Bundle args = new Bundle();
        args.putString(ARG_USER_ID, userId);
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
        View view = inflater.inflate(R.layout.fragment_curr_consult, container, false);

        RVconsult = view.findViewById(R.id.RVcurrentConsult);
        RVconsult.setHasFixedSize(true);
        RVconsult.setLayoutManager(new LinearLayoutManager(requireContext()));

        CAadapter = new ConsultsAdapter(requireContext(), consults);
        RVconsult.setAdapter(CAadapter);

        fillRecycleViewWithConsults();

        return view;
    }

    public void fillRecycleViewWithConsults() {
        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        UserDBHelper UserdbHelper = UserDBHelper.getInstance();

        ConsultDBHelper ConsultdbHelper = ConsultDBHelper.getInstance();

        if (user != null) {
            String currUser_id = user.getUid();

            //ir buscar todas as consultas com o id do paciente
            ConsultdbHelper.getAllUserConsults(currUser_id)
                    .observe(getViewLifecycleOwner(), consultas -> {
                        if (consultas != null) {
                            consults.clear();
                            consults.addAll(consultas);
                            CAadapter.notifyDataSetChanged();
                        }
                    });
        }
        }
    }

    /*
    private void carregarHospitais(Runnable next) {
        db.collection("Hospital")
                .get()
                .addOnSuccessListener(query -> {
                    nomeHospitais.clear();

                    for (QueryDocumentSnapshot d : query) {
                        String id = d.getString("id");
                        nomeHospitais.put(id, d.getString("nome"));
                    }

                    next.run();
                });
    }

    // ---------- MEDICOS ----------
    private void carregarMedicos(Runnable next) {
        db.collection("Medico")
                .get()
                .addOnSuccessListener(query -> {
                    nomeMedicos.clear();

                    for (QueryDocumentSnapshot d : query) {
                        String id = d.getString("id");
                        nomeMedicos.put(id, d.getString("nome"));
                    }

                    next.run();
                });
    }

    // ---------- PACIENTE (Apenas Consultas) ----------
    private void carregarConsultasPaciente() {
        db.collection("Consultas")
                .whereEqualTo("idPaciente", (int) idUser)
                .whereEqualTo("estado", "concluida")
                .get()
                .addOnSuccessListener(query -> {

                    consultas.clear();
                    for (QueryDocumentSnapshot d : query) {
                        consultas.add(d.toObject(Consulta.class));
                    }

                    recycler.setAdapter(new HistoricoPacienteAdapter(
                            consultas, nomeMedicos, nomeHospitais
                    ));
                });
                }
                */

