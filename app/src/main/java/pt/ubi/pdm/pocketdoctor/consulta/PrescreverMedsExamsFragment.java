package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.InicioMedicoFragment;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;
import pt.ubi.pdm.pocketdoctor.database.HospitalDBHelper;
import pt.ubi.pdm.pocketdoctor.exame.AddExamFragment;
import pt.ubi.pdm.pocketdoctor.exame.AddExamsAdapter;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.medicamento.AddMedsAdapter;
import pt.ubi.pdm.pocketdoctor.medicamento.AddMedsFragment;
import pt.ubi.pdm.pocketdoctor.medicamento.MedicamentosDosPacientes;

public class PrescreverMedsExamsFragment extends Fragment {
    private static final String ITEM_ID = "item_id";
    private String consultId;
    private EditText ETcomentarios;
    private ImageView IVexpandIconMeds, IVexpandIconExames;
    private Button BTaddMedicamento, BTaddExame, BTfinalizarConsulta;
    private RecyclerView RVmedicamentos, RVexames;
    private LinearLayout LLheaderExames, LLexpandExames, LLheaderMeds, LLexpandMeds;
    private TextView TVnoExams, TVnoMeds;
    private ImageButton BTeditar, BTconfirmar, BTcancelar;
    private String originalText = "";
    LinearLayout LLconteudoPrincipal;
    LinearLayout LLemptyState;

    public PrescreverMedsExamsFragment() {
        // Required empty public constructor
    }

    public static PrescreverMedsExamsFragment newInstance(String itemId) {
        PrescreverMedsExamsFragment fragment = new PrescreverMedsExamsFragment();
        Bundle args = new Bundle();
        args.putString(ITEM_ID, itemId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            consultId = getArguments().getString(ITEM_ID);
        }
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
        TVnoExams = view.findViewById(R.id.TVnoExams);
        TVnoMeds = view.findViewById(R.id.TVnoMeds);
        BTeditar = view.findViewById(R.id.BTeditar);
        BTconfirmar = view.findViewById(R.id.BTconfirmar);
        BTcancelar = view.findViewById(R.id.BTcancelar);
        BTfinalizarConsulta = view.findViewById(R.id.BTfinalizarConsulta);
        LLconteudoPrincipal = view.findViewById(R.id.LLconteudoPrincipal);
        LLemptyState = view.findViewById(R.id.LLemptyState);

        initCardsExpansiveis();
        toggleEditing(false);

        if(consultId == null){
            //verificar se na base de dados algo decorre
            String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
            ConsultDBHelper.getInstance().getConsultsADecorrer(userId).observe(getViewLifecycleOwner(), listaConsultas -> {
                if (listaConsultas != null && !listaConsultas.isEmpty()) {
                    consultId = listaConsultas.get(0).getId();
                }
            });
        }

        //for now quando receber o idConsulta do inicio tirar
        //fazer check se nao existir consutla nao mostrar nada
        TVnoMeds.setVisibility(View.VISIBLE);
        TVnoExams.setVisibility(View.VISIBLE);

        existemConsultasADecorrer();

        if (consultId != null) {
            LiveData<Consulta> consultaLiveData = ConsultDBHelper.getInstance().getConsult(consultId);
            consultaLiveData.observe(getViewLifecycleOwner(), new Observer<Consulta>() {
                @Override
                public void onChanged(Consulta consulta) {
                    if (consulta != null) {
                        originalText = consulta.getComentariosMedico();
                    }
                }
            });

            //verificar se existem medicamentos
            LiveData<List<MedicamentosDosPacientes>> medsLiveData = ConsultDBHelper.getInstance().getAllMedicine(consultId);
            medsLiveData.observe(getViewLifecycleOwner(), new Observer<List<MedicamentosDosPacientes>>() {
                @Override
                public void onChanged(List<MedicamentosDosPacientes> meds) {
                    if (meds != null && !meds.isEmpty()) {
                        TVnoMeds.setVisibility(View.GONE);
                        RVmedicamentos.setLayoutManager(new LinearLayoutManager(getContext()));
                        AddMedsAdapter adapter = new AddMedsAdapter(getContext(), meds);
                        RVmedicamentos.setAdapter(adapter);
                        RVmedicamentos.setHasFixedSize(true);
                    } else {
                        TVnoMeds.setVisibility(View.VISIBLE);
                    }
                }
            });

            //verificar se existem exames
            LiveData<List<Exame>> examsLiveData = HospitalDBHelper.getInstance().getAllExams(consultId);
            examsLiveData.observe(getViewLifecycleOwner(), new Observer<List<Exame>>() {
                @Override
                public void onChanged(List<Exame> exams) {
                    if (exams != null && !exams.isEmpty()) {
                        TVnoExams.setVisibility(View.GONE);
                        RVexames.setLayoutManager(new LinearLayoutManager(getContext()));
                        AddExamsAdapter adapter = new AddExamsAdapter(getContext(), exams);
                        RVexames.setAdapter(adapter);
                        RVexames.setHasFixedSize(true);
                    } else {
                        TVnoExams.setVisibility(View.VISIBLE);
                    }
                }
            });

            //iniciar o modo de editar a informação adicional
            BTeditar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toggleEditing(true);
                }
            });

            //cancelar a edição e restaurar o texto original
            BTcancelar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (originalText.isEmpty()) {
                        ETcomentarios.setText("");
                    } else {
                        ETcomentarios.setText(originalText);
                    }
                    toggleEditing(false);
                }
            });

            //TROCAR PARA GUARDAR MESMO NA BASE DE DADOS
            BTconfirmar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    originalText = ETcomentarios.getText().toString();
                    ConsultDBHelper.getInstance().atualizarComentario(consultId, originalText);
                    toggleEditing(false);
                }
            });

            //atualizar o estado da consulta para concluida
            BTfinalizarConsulta.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (consultId != null && !consultId.isEmpty()) {

                        //mudar o estado para concluida e salvar
                        String estado = "concluida";
                        ConsultDBHelper.getInstance().atualizarEstadoConsulta(consultId, estado);

                        Toast.makeText(getContext(), "Consulta concluída com sucesso", Toast.LENGTH_SHORT).show();
                        AppCompatActivity activity = (AppCompatActivity) requireActivity();

                        activity.getSupportFragmentManager()
                                .beginTransaction()
                                .replace(R.id.fragment_container, new InicioMedicoFragment())
                                .commit();

                        consultId = null;
                    }
                    toggleEditing(false);
                }
            });


            //botões de adicionar medicamentos e exames
            BTaddExame.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changeFragment(new AddExamFragment());
                }
            });

            BTaddMedicamento.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changeFragment(new AddMedsFragment());
                }
            });
        }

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

    //mudar o estado dos elementos da interface para permitir ou não a edição dos comentarios
    private void toggleEditing(boolean edit) {
        if (edit) {
            ETcomentarios.setKeyListener(new EditText(getContext()).getKeyListener());
            BTeditar.setVisibility(View.GONE);
            BTconfirmar.setVisibility(View.VISIBLE);
            BTcancelar.setVisibility(View.VISIBLE);
        } else {
            ETcomentarios.setKeyListener(null);
            BTeditar.setVisibility(View.VISIBLE);
            BTconfirmar.setVisibility(View.GONE);
            BTcancelar.setVisibility(View.GONE);
        }
    }

    private void changeFragment(Fragment frg) {
        AppCompatActivity activity = (AppCompatActivity) requireActivity();

        activity.getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, frg)
                .addToBackStack(null)
                .commit();
    }

    private void existemConsultasADecorrer(){
        if (consultId == null) {
            LLconteudoPrincipal.setVisibility(View.GONE);
            LLemptyState.setVisibility(View.VISIBLE);
        } else {
            LLconteudoPrincipal.setVisibility(View.VISIBLE);
            LLemptyState.setVisibility(View.GONE);
        }
    }
}