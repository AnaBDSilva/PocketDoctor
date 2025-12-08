package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.classes.ConsultaDetalhada;
import pt.ubi.pdm.pocketdoctor.database.AllUserConsultsDetailed;

public class CurrConsultFragment extends Fragment {
    private static final String ARG_USER_ID = "user_id01";
    private String userId;
    private LinearLayout LLemptyState;
    private RecyclerView RVconsult;
    private ConsultsAdapter CAadapter;
    private ArrayList<ConsultaDetalhada> consults = new ArrayList<>();

    private AllUserConsultsDetailed viewModel;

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

        CAadapter = new ConsultsAdapter(requireContext());
        RVconsult.setAdapter(CAadapter);
        LLemptyState = view.findViewById(R.id.LLemptyState);

        return view;
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(AllUserConsultsDetailed.class);

        viewModel.getConsultasDetalhadas().observe(getViewLifecycleOwner(), listaDetalhada -> {
            if (listaDetalhada != null) {
                CAadapter.setConsultas(new ArrayList<>(listaDetalhada));

                if (listaDetalhada.isEmpty()) {
                    RVconsult.setVisibility(View.GONE);
                    LLemptyState.setVisibility(View.VISIBLE);
                } else {
                    RVconsult.setVisibility(View.VISIBLE);
                    LLemptyState.setVisibility(View.GONE);
                }
            } else {
                RVconsult.setVisibility(View.GONE);
                LLemptyState.setVisibility(View.VISIBLE);
            }
        });
    }
    }


