package pt.ubi.pdm.pocketdoctor.exame;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.Date;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.ConsultsAdapter;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CurrExamFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CurrExamFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;

    public CurrExamFragment() {
    }

    public static CurrExamFragment newInstance(String userId) {
        CurrExamFragment fragment = new CurrExamFragment();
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
        View view = inflater.inflate(R.layout.fragment_curr_exam, container, false);

        //mudar para ir buscar e encher a lista com consultas da base da dados
        //a usar o user_id
        ArrayList<Consulta> consults = new ArrayList<>();
        consults.add(new Consulta(
                "103",
                203,
                "Pediatria",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                "102",
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                "102",
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                "102",
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                "102",
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));
        consults.add(new Consulta(
                "102",
                202,
                "Dermatologia",
                new Date(),
                new ArrayList<>()
        ));

        RecyclerView RVexam = (RecyclerView) view.findViewById(R.id.RVcurrentExam);
        ConsultsAdapter CAexam = new ConsultsAdapter(requireContext(),consults);
        RVexam.setHasFixedSize(true);
        RVexam.setLayoutManager(new LinearLayoutManager(requireContext()));
        RVexam.setAdapter(CAexam);
        return view;
    }
}