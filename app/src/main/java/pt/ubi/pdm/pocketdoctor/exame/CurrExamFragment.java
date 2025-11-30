package pt.ubi.pdm.pocketdoctor.exame;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Date;

import pt.ubi.pdm.pocketdoctor.HomeFragment;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.ConsultsAdapter;
import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

public class CurrExamFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;

    public CurrExamFragment() {
    }

    public static CurrExamFragment newInstance(String userId) {
        CurrExamFragment fragment = new CurrExamFragment();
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
        View view = inflater.inflate(R.layout.fragment_curr_exam, container, false);

        //mudar para ir buscar e encher a lista com consultas da base da dados
        //a usar o user_id

        RecyclerView RVexam = view.findViewById(R.id.RVcurrentExam);
        RVexam.setHasFixedSize(true);
        RVexam.setLayoutManager(new LinearLayoutManager(requireContext()));

        ArrayList<Exame> exams = new ArrayList<>();
        ExamsAdapter CAadapter = new ExamsAdapter(requireContext(), exams);
        RVexam.setAdapter(CAadapter);

        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        String user_id = user.getUid();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Utilizadores")
                .document(user_id)
                .get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            DocumentSnapshot document = task.getResult();
                            if (document.exists()) {
                                Paciente user = document.toObject(Paciente.class);
                                int id = user.getId();
                                db.collection("Exames")
                                        .whereEqualTo("idPaciente", id)
                                        .get()
                                        .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                                            @Override
                                            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                                                if (task.isSuccessful()) {
                                                    exams.clear();
                                                    for (QueryDocumentSnapshot document : task.getResult()) {
                                                        Exame c = document.toObject(Exame.class);
                                                        exams.add(c);
                                                    }

                                                    CAadapter.notifyDataSetChanged();
                                                }
                                            }
                                        });
                            }
                        }
                    }
                });

        return view;
    }
}