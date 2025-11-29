package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Date;

import pt.ubi.pdm.pocketdoctor.HomeFragment;
import pt.ubi.pdm.pocketdoctor.R;

public class CurrConsultFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;

    public CurrConsultFragment() {}
    public static CurrConsultFragment newInstance(String userId) {
        CurrConsultFragment fragment = new CurrConsultFragment();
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
        View view = inflater.inflate(R.layout.fragment_curr_consult, container, false);

        //mudar para ir buscar e encher a lista com consultas da base da dados
        //a usar o user_id
        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        int user_id = user.getUid();



        FirebaseFirestore db = FirebaseFirestore.getInstance();
        db.collection("Consultas")
                .whereEqualTo("id", id)
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                Log.d(TAG, document.getId() + " => " + document.getData());
                            }
                        } else {
                            Log.d(TAG, "Error getting documents: ", task.getException());
                        }
                    }
                });


        ArrayList<Consulta> consults = new ArrayList<>();
        consults.add(new Consulta(
                103,
                203,
                "Pediatria",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                102,
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                102,
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                102,
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                102,
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                102,
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));

        RecyclerView RVconsult = (RecyclerView) view.findViewById(R.id.RVcurrentConsult);
        ConsultsAdapter CAadapter = new ConsultsAdapter(requireContext(), consults);
        RVconsult.setHasFixedSize(true);
        RVconsult.setLayoutManager(new LinearLayoutManager(requireContext()));
        RVconsult.setAdapter(CAadapter);
        return view;
    }
}