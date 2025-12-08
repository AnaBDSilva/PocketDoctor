package pt.ubi.pdm.pocketdoctor.medicamento;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.exame.ExamsAdapter;

public class CurrMedsFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;

    public CurrMedsFragment() {
    }

    public static CurrMedsFragment newInstance(String userId) {
        CurrMedsFragment fragment = new CurrMedsFragment();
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
        View view = inflater.inflate(R.layout.fragment_curr_meds, container, false);

        RecyclerView RVmeds = view.findViewById(R.id.RVcurrentMeds);
        RVmeds.setHasFixedSize(true);
        RVmeds.setLayoutManager(new LinearLayoutManager(requireContext()));

        ArrayList<MedicamentosDosPacientes> meds = new ArrayList<>();
        MedsAdapter CAadapter = new MedsAdapter(requireContext(), meds);
        RVmeds.setAdapter(CAadapter);

        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        String user_id = user.getUid();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);

        Date dataAtual = cal.getTime();

        db.collection("MedicamentosDosPacientes")
                .whereEqualTo("idPaciente", user_id)
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            meds.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                MedicamentosDosPacientes c = document.toObject(MedicamentosDosPacientes.class);

                                if (c.getDataLimite() == null || !c.getDataLimite().before(dataAtual)) {
                                    meds.add(c);
                                }
                            }

                            CAadapter.notifyDataSetChanged();
                        }
                    }
                });

        return view;
    }
}