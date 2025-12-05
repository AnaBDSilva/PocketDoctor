package pt.ubi.pdm.pocketdoctor.consulta;

import static android.content.ContentValues.TAG;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.Horario;
import pt.ubi.pdm.pocketdoctor.HorarioAdapter;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;
import pt.ubi.pdm.pocketdoctor.database.HospitalDBHelper;
import pt.ubi.pdm.pocketdoctor.database.UserDBHelper;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.utilizador.classes.Medico;

public class EditConsultFragment extends Fragment {
    private static final String ITEM_ID = "item_id";
    private ImageButton BTvoltar, BTeditar, BTcheck, BTcancelar;
    private Spinner SPcategoria;
    private TextView TVhorarioAtual;
    private EditText ETinfoAdicional, ETescolherData;
    private MaterialButton BTguardar;
    private String originalText = "", medicoSelecionadoId;
    private LinearLayout LLexpand, LLheader, LLdiasCards;
    private ImageView IVexpandIcon;
    private HorarioAdapter horarioAdapter;
    private Medico medicoSelecionado;
    private Hospital hospitalSelecionado;
    private LocalDate dataSelecionadaConsulta;
    private String horaSelecionada;
    private Date dateAtual;
    private RecyclerView RVhorarios;
    private boolean tooLate = false;

    public EditConsultFragment() {
        // Required empty public constructor
    }

    public static EditConsultFragment newInstance(String itemId) {
        EditConsultFragment fragment = new EditConsultFragment();
        Bundle args = new Bundle();
        args.putString(ITEM_ID, itemId);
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
        View view = inflater.inflate(R.layout.fragment_edit_consult, container, false); // Adapte o nome do arquivo se necessário

        //ir buscar os elementos da interface
        BTvoltar = view.findViewById(R.id.BTvoltar);
        SPcategoria = view.findViewById(R.id.SPcategoria);
        TVhorarioAtual = view.findViewById(R.id.TVhorarioAtual);
        BTeditar = view.findViewById(R.id.BTeditar);
        ETinfoAdicional = view.findViewById(R.id.ETinfoAdicional);
        BTguardar = view.findViewById(R.id.BTguardar);
        BTcancelar = view.findViewById(R.id.BTcancelar);
        BTcheck = view.findViewById(R.id.BTconfirmar);
        LLexpand = view.findViewById(R.id.LLexpand);
        LLheader = view.findViewById(R.id.LLheader);
        IVexpandIcon = view.findViewById(R.id.IVexpandIcon);
        LLdiasCards = view.findViewById(R.id.LLdiasCards);
        ETescolherData = view.findViewById(R.id.ETescolherData);
        RVhorarios = view.findViewById(R.id.RVhorarios);

        //inicializar com o estado de não editar
        toggleEditing(false);

        //inicializar os elementos da interface com a informação da consulta atual
        if (getArguments() != null) {
            String idConsulta = getArguments().getString(ITEM_ID);
            LiveData<Consulta> consultaLiveData = ConsultDBHelper.getInstance().getConsult(idConsulta);
            consultaLiveData.observe(getViewLifecycleOwner(), new Observer<Consulta>() {
                @Override
                public void onChanged(Consulta consulta) {
                    if (consulta != null) {
                        medicoSelecionadoId = consulta.getIdMedico();
                        originalText = consulta.getInfoAdicional();
                        ETinfoAdicional.setText(originalText);
                        TVhorarioAtual.setText(consulta.getDataFormatada());
                        dateAtual = consulta.getData();
                        setSpinnerCategory(consulta.getCategoria());

                        Instant startInstant = Instant.now();
                        Instant endInstant = dateAtual.toInstant();
                        Duration duration = Duration.between(startInstant, endInstant);
                        if (Math.abs(duration.toHours()) <= 48 || endInstant.isBefore(Instant.now()))
                            isTooLate(true);
                        else
                            isTooLate(false);

                        //ir buscar o médico da consulta atual para depois descobrir que mais horarios esta disponivel
                        carregarMedico(medicoSelecionadoId, consulta.getIdHospital());
                    }
                }
            });
        }

        //voltar para a lista das consultas currentes
        BTvoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppCompatActivity activity = (AppCompatActivity) v.getContext();

                activity.getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new CurrConsultFragment())
                        .commit();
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
                if(originalText.isEmpty()){
                    ETinfoAdicional.setText("");
                }else{
                    ETinfoAdicional.setText(originalText);
                }
                toggleEditing(false);
            }
        });

        //guardar o novo texto como original
        BTcheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getArguments() != null) {
                    String idConsulta = getArguments().getString(ITEM_ID);
                    originalText = ETinfoAdicional.getText().toString();
                }
                toggleEditing(false);
            }
        });

        //guardar todas as informaçoes atuais na base de dados, ao atualizar a consulta
        BTguardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getArguments() != null) {
                    String idConsulta = getArguments().getString(ITEM_ID);
                    String cat = SPcategoria.getSelectedItem().toString();
                    originalText = ETinfoAdicional.getText().toString();
                    if(horaSelecionada != null & dataSelecionadaConsulta != null){
                        LocalDateTime localDateTime = dataSelecionadaConsulta.atTime(LocalTime.parse(horaSelecionada));
                        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
                        Date data = Date.from(instant);
                        ConsultDBHelper.getInstance().atualizarConsulta(idConsulta, cat, horaSelecionada, data, originalText);
                    }else{
                        ConsultDBHelper.getInstance().atualizarConsulta(idConsulta, cat, horaSelecionada, dateAtual, originalText);
                    }
                    Toast.makeText(getContext(), "Consulta alterada com sucesso", Toast.LENGTH_SHORT).show();
                    AppCompatActivity activity = (AppCompatActivity) requireActivity();

                    activity.getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragment_container, new CurrConsultFragment())
                            .commit();
                }
                toggleEditing(false);
            }
        });

        return view;
    }

    //mudar o estado dos elementos da interface para permitir ou não a edição da info adicional
    private void toggleEditing(boolean edit) {
        if (edit) {
            ETinfoAdicional.setKeyListener(new EditText(getContext()).getKeyListener());
            BTeditar.setVisibility(View.GONE);
            BTcheck.setVisibility(View.VISIBLE);
            BTcancelar.setVisibility(View.VISIBLE);
        } else {
            ETinfoAdicional.setKeyListener(null);
            BTeditar.setVisibility(View.VISIBLE);
            BTcheck.setVisibility(View.GONE);
            BTcancelar.setVisibility(View.GONE);
        }
    }

    //iniciar o spinner com a categoria atual da consulta
    private void setSpinnerCategory(String cat){
        String[] categoriasArray = getResources().getStringArray(R.array.categorias2);

        int indiceDaSelecao = 0;

        for (int i = 0; i < categoriasArray.length; i++) {
            if (categoriasArray[i].equals(cat)) {
                indiceDaSelecao = i;
                break;
            }
        }

        SPcategoria.setSelection(indiceDaSelecao);
    }

    //abrir o datepicker para permitir ao paciente escolher um novo dia para a consulta
    private void abrirDatePicker() {
        if (medicoSelecionado == null) {
            Toast.makeText(requireContext(), "Aguardando dados do médico.", Toast.LENGTH_SHORT).show();
            return;
        }

        LocalDate hoje = LocalDate.now();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                getContext(),
                (view, year, month, dayOfMonth) -> {
                    LocalDate dataSelecionada = LocalDate.of(year, month + 1, dayOfMonth);
                    horarioAdapter.limparSelecao();
                    processarDataSelecionada(dataSelecionada);
                },
                hoje.getYear(),
                hoje.getMonthValue() - 1,
                hoje.getDayOfMonth()
        );

        //impede escolher datas passadas
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

        datePickerDialog.show();
    }


    //ir buscar as horas a que o médico está disponivel
    private List<String> obterHorasDoMedico(String diaSemana) {

        if (medicoSelecionado == null || hospitalSelecionado == null)
            return null;

        Map<String, Horario> mapa = medicoSelecionado.getHorarios();
        if (mapa == null) return null;

        Horario horarioNoHospital = mapa.get(hospitalSelecionado.getId());
        if (horarioNoHospital == null) return null;

        if (horarioNoHospital.dias == null) return null;

        return horarioNoHospital.dias.get(diaSemana.toLowerCase());
    }

    private void processarDataSelecionada(LocalDate data) {

        ETescolherData.setText(data.toString());
        this.dataSelecionadaConsulta = data;

        if (medicoSelecionado == null) {
            Toast.makeText(requireContext(),
                    "Aguardando dados do médico.", Toast.LENGTH_SHORT).show();
            return;
        }

        String diaSemana = obterDiaDaSemana(data);
        List<String> horasDisponiveis = obterHorasDoMedico(diaSemana);

        if (horasDisponiveis == null || horasDisponiveis.isEmpty()) {
            horarioAdapter.updateList(new ArrayList<>());
            Toast.makeText(requireContext(),
                    "O médico não atende neste dia.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Consultas")
                .whereEqualTo("idMedico", medicoSelecionado.getId()) // Use o ID do Medico
                .whereEqualTo("data", data)
                .get()
                .addOnSuccessListener(query -> {

                    List<String> horasOcupadas = new ArrayList<>();

                    for (DocumentSnapshot doc : query) {
                        horasOcupadas.add(doc.getString("hora"));
                    }

                    // Atualiza o adapter
                    horarioAdapter.updateListComHorasOcupadas(horasDisponiveis, horasOcupadas);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(requireContext(), "Erro ao carregar horários ocupados",
                                Toast.LENGTH_SHORT).show()
                );
    }


    private String obterDiaDaSemana(LocalDate data) {
        switch (data.getDayOfWeek()) {
            case MONDAY: return "segunda";
            case TUESDAY: return "terça";
            case WEDNESDAY: return "quarta";
            case THURSDAY: return "quinta";
            case FRIDAY: return "sexta";
            case SATURDAY: return "sábado";
            case SUNDAY: return "domingo";
        }
        return "";
    }

    //ir buscar o médico da consulta à base de dados
    private void carregarMedico(String medicoSelecionadoId, String hospitalId){
        UserDBHelper.getInstance().getDoctor(medicoSelecionadoId).observe(getViewLifecycleOwner(), new Observer<Medico>() {
            @Override
            public void onChanged(Medico medico) {
                if(medico != null){
                    medicoSelecionado = medico;
                    carregarHospital(hospitalId);
                }
            }
        });
    }

    //expor as cartas que vão ter os dias especificos onde os medicos estao disponiveis
    private void adicionarCardsDosDias() {
        if (medicoSelecionado == null || LLdiasCards == null || hospitalSelecionado.getId() == null) {
            return;
        }
        LLdiasCards.removeAllViews();

        Map<String, Horario> mapa = medicoSelecionado.getHorarios();
        if (mapa == null) return;

        // Acessar o horário específico do hospital (usando o ID String como chave)
        Horario horario = mapa.get(hospitalSelecionado.getId());
        if (horario == null || horario.dias == null) return;

        for (String dia : horario.dias.keySet()) {

            // inflar layout do CardView (R.layout.item_dia é um ID de layout que deve existir)
            View card = LayoutInflater.from(requireContext())
                    .inflate(R.layout.item_dia, LLdiasCards, false);

            TextView tvDia = card.findViewById(R.id.tvDiaCard);

            // Formatar "segunda" -> "Segunda"
            String diaFormatado = dia.substring(0,1).toUpperCase() + dia.substring(1).toLowerCase();
            tvDia.setText(diaFormatado);

            LLdiasCards.addView(card);
        }
    }

    //ir buscar o hospital pois dependendo do hospital cada medico pode ter horas diferentes
    private void carregarHospital(String hospitalId){
        HospitalDBHelper.getInstance().getUserHospital(hospitalId).observe(getViewLifecycleOwner(), new Observer<Hospital>() {
            @Override
            public void onChanged(Hospital hospital) {
                if(hospital != null){
                    hospitalSelecionado = hospital;
                    adicionarCardsDosDias();
                }
            }
        });
    }

    //definir o comportamente da carta, como ela deve expandir e como o botão deve reagir
    private void initHorarioCardExpansivel(){
        LLheader.setOnClickListener(v -> {
            if (LLexpand.getVisibility() == View.GONE) {
                LLexpand.setVisibility(View.VISIBLE);
                IVexpandIcon.animate().rotation(180).setDuration(200).start();
            } else {
                LLexpand.setVisibility(View.GONE);
                IVexpandIcon.animate().rotation(0).setDuration(200).start();
            }
        });
    }

    private void isTooLate(boolean isTooLate){
        //impedir que se faltarem 48 horas para a consulta que possam editar
        if(!isTooLate){
            //inicializar a card expansivel do horario, para mostrar default o horario atual
            //e se expandir mostrar opçoes de horarios para mudar
            initHorarioCardExpansivel();

            //inicializar e definir a recycle view com os horarios
            RVhorarios.setLayoutManager(new GridLayoutManager(requireContext(), 3));
            horarioAdapter = new HorarioAdapter(new ArrayList<>(), horario -> {
                horaSelecionada = horario;
                Toast.makeText(requireContext(), "Hora selecionada: " + horario, Toast.LENGTH_SHORT).show();
            });
            RVhorarios.setAdapter(horarioAdapter);

            //Obter o container onde os dias que o medico esta disponivel serão colocados
            LLdiasCards.removeAllViews(); // limpar antes de adicionar novos

            //quando clicar na edit text da data, abrir date picker
            ETescolherData.setOnClickListener(v -> abrirDatePicker());
            IVexpandIcon.setVisibility(View.VISIBLE);
        }else{
            //its too late now, nem mostrar o botao, nem inicializar nada
            IVexpandIcon.setVisibility(View.GONE);
        }
    }

}