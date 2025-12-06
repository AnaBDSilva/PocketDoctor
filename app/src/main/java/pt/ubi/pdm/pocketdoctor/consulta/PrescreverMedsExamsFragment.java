package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;

import pt.ubi.pdm.pocketdoctor.R;

public class PrescreverMedsExamsFragment extends Fragment {
    private EditText ETcomentarios;
    private LinearLayout LLheaderMeds;
    private LinearLayout LLexpandMeds;
    private ImageView IVexpandIconMeds;
    private Button BTaddMedicamento;
    private RecyclerView RVmedicamentos;
    private LinearLayout LLheaderExames;
    private LinearLayout LLexpandExames;
    private ImageView IVexpandIconExames;
    private Button BTaddExame;
    private RecyclerView RVexames;

    public PrescreverMedsExamsFragment() {
        // Required empty public constructor
    }

    public static PrescreverMedsExamsFragment newInstance() {
        PrescreverMedsExamsFragment fragment = new PrescreverMedsExamsFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_prescrever_meds_exams, container, false);

        ETcomentarios = view.findViewById(R.id.ETcomentarios);
        LLheaderMeds = view.findViewById(R.id.LLheaderMeds);
        LLexpandMeds = view.findViewById(R.id.LLexpandMeds);
        IVexpandIconMeds = view.findViewById(R.id.IVexpandIconMeds);
        BTaddMedicamento = view.findViewById(R.id.BTaddMedicamento);
        RVmedicamentos = view.findViewById(R.id.RVmedicamentos);
        LLheaderExames = view.findViewById(R.id.LLheaderExames);
        LLexpandExames = view.findViewById(R.id.LLexpandExames);
        IVexpandIconExames = view.findViewById(R.id.IVexpandIconExames);
        BTaddExame = view.findViewById(R.id.BTaddExame);
        RVexames = view.findViewById(R.id.RVexames);

        initCardsExpansiveis();



        return view;
    }

    private void initCardsExpansiveis() {
        // Inicializa o Card de Medicamentos
        initCardExpansivel(LLheaderMeds, LLexpandMeds, IVexpandIconMeds);

        // Inicializa o Card de Exames
        initCardExpansivel(LLheaderExames, LLexpandExames, IVexpandIconExames);
    }

    private void initCardExpansivel(LinearLayout header, LinearLayout expandableLayout, ImageView expandIcon) {
        header.setOnClickListener(v -> {
            if (expandableLayout.getVisibility() == View.GONE) {
                // Expande o card
                expandableLayout.setVisibility(View.VISIBLE);
                expandIcon.animate().rotation(180).setDuration(200).start();
            } else {
                // Colapsa o card
                expandableLayout.setVisibility(View.GONE);
                expandIcon.animate().rotation(0).setDuration(200).start();
            }
        });
    }
}