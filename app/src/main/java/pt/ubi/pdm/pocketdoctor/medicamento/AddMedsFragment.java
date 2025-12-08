package pt.ubi.pdm.pocketdoctor.medicamento;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.consulta.PrescreverMedsExamsFragment;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;
import pt.ubi.pdm.pocketdoctor.database.HospitalDBHelper;
import pt.ubi.pdm.pocketdoctor.exame.AddExamsAdapter;
import pt.ubi.pdm.pocketdoctor.exame.Exame;

public class AddMedsFragment extends Fragment {
    private static final String ITEM_ID = "item_id";
    //esta hardcoded enquanto nao recebos ids

    private String consultId = "byzgue4n7kugADLGMqpr";
    private ImageButton BTvoltar;
    private Spinner SPnomeMedicamento;
    private EditText ETnomeMedicamentoManual;

    private EditText ETdosagem;

    private EditText ETinstrucoes;
    private List<Medicamentos> allMeds = new ArrayList<>();

    private AppCompatButton BTadicionarMedicamento;
    private CheckBox CBdataLimite;
    private EditText ETdataLimite;

    public AddMedsFragment() {
        // Required empty public constructor
    }

    public static AddMedsFragment newInstance(String itemId) {
        AddMedsFragment fragment = new AddMedsFragment();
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
        View view = inflater.inflate(R.layout.fragment_add_meds, container, false);

        BTvoltar = view.findViewById(R.id.BTvoltar);
        SPnomeMedicamento = view.findViewById(R.id.SPnomeMedicamento);
        ETnomeMedicamentoManual = view.findViewById(R.id.ETnomeMedicamentoManual);
        ETdosagem = view.findViewById(R.id.ETdosagem);
        ETinstrucoes = view.findViewById(R.id.ETinstrucoes);
        BTadicionarMedicamento = view.findViewById(R.id.BTadicionarMedicamento);

        //voltar para a consulta atual
        BTvoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppCompatActivity activity = (AppCompatActivity) v.getContext();

                activity.getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new PrescreverMedsExamsFragment())
                        .commit();
            }
        });

        //dar load ao medicamentos existentes
        LiveData<List<Medicamentos>> medsLiveData = ConsultDBHelper.getInstance().getAllMeds();
        medsLiveData.observe(getViewLifecycleOwner(), new Observer<List<Medicamentos>>() {
            @Override
            public void onChanged(List<Medicamentos> meds) {
                if (meds != null) {
                    allMeds = new ArrayList<>(meds);
                    List<String> nomesMedicamentos = new ArrayList<>();

                    nomesMedicamentos.add("Selecione um medicamento...");

                    for (Medicamentos med : meds) {
                        nomesMedicamentos.add(med.getNome());
                    }

                    //inicializar o spinner com os medicamentos existentes
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            Objects.requireNonNull(getContext()),
                            android.R.layout.simple_spinner_item,
                            nomesMedicamentos
                    );

                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    SPnomeMedicamento.setAdapter(adapter);
                }
            }
        });


        //se selecionar algo no spinner entao poem esse nome no edit text
        //se so escrever no edit text nao faz nada
        //assim vamos buscar sempre da edittext mesmo que seja selecionado no spinner
        SPnomeMedicamento.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String itemSelecionado = parent.getItemAtPosition(position).toString();
                if (!itemSelecionado.equals("Selecione um medicamento...")) {
                    ETnomeMedicamentoManual.setText(itemSelecionado);
                    String dosagem = "";
                    //ir buscar a dosagem do medicamento a base de dados
                    for (Medicamentos med : allMeds) {
                        if (med.getNome().equals(itemSelecionado)) {
                            dosagem = med.getDosagem();
                            break;
                        }
                    }
                    ETdosagem.setText(dosagem);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        CBdataLimite = view.findViewById(R.id.CBdataLimite);
        ETdataLimite = view.findViewById(R.id.ETdataLimite);

        CBdataLimite.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                ETdataLimite.setVisibility(View.VISIBLE);
                ETdataLimite.setOnClickListener(v -> {
                    abrirDatePicker();
                });
            } else {
                ETdataLimite.setVisibility(View.GONE);
                ETdataLimite.setText("");
                ETdataLimite.setOnClickListener(null);
            }
        });

        //receitar o medicamentos ao paciente
        BTadicionarMedicamento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = ETnomeMedicamentoManual.getText().toString().trim();
                String dosagem = ETdosagem.getText().toString().trim();
                String instrucoes = ETinstrucoes.getText().toString().trim();

                //verificacoes de campos obrigatorios para a receita do medicamento
                if (TextUtils.isEmpty(nome)) {
                    Toast.makeText(getContext(), "Por favor, insira o nome do medicamento.", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(dosagem)) {
                    Toast.makeText(getContext(), "Por favor, selecione a dosagem.", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(instrucoes)) {
                    Toast.makeText(getContext(), "Por favor, insira as instruções de uso.", Toast.LENGTH_SHORT).show();
                    return;
                }

                Date dataLimiteParaGuardar = null;
                if (CBdataLimite.isChecked()) {
                    String dataTxt = ETdataLimite.getText().toString().trim();

                    if (dataTxt.isEmpty()) {
                        Toast.makeText(getContext(), "Por favor, preencha a data limite.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    sdf.setLenient(false);

                    try {
                        dataLimiteParaGuardar = sdf.parse(dataTxt);
                    } catch (ParseException e) {
                        Toast.makeText(getContext(), "Formato de data inválido. Use DD/MM/AAAA", Toast.LENGTH_SHORT).show();
                    }
                }

                //ir buscar info da consulta para associar o idpaciente e idmedico ao medicamento
                LiveData<Consulta> consultLiveData = ConsultDBHelper.getInstance().getConsult(consultId);
                consultLiveData.observe(getViewLifecycleOwner(), new Observer<Consulta>() {
                    @Override
                    public void onChanged(Consulta consulta) {
                        if (consulta != null) {
                            consultLiveData.removeObserver(this);

                            //inicializar um medicamento com as informaçoes inseridas e guardar na base de dados
                            MedicamentosDosPacientes med1 = new MedicamentosDosPacientes();
                            med1.setIdConsulta(consultId);
                            med1.setIdPaciente(consulta.getIdPaciente());
                            med1.setIdMedico(consulta.getIdMedico());
                            med1.setNome(nome);
                            med1.setDosagem(dosagem);
                            med1.setInstrucoes(instrucoes);
                            ConsultDBHelper.getInstance().adicionarMedicamento(med1, getContext());
                            limparCampos();
                        }
                    }
                });

            }
        });

        return view;
    }

    //limpar os campos apos receitar um medicamento 
    public void limparCampos() {
        ETdosagem.setText("");
        ETnomeMedicamentoManual.setText("");
        SPnomeMedicamento.setSelection(0);
        ETinstrucoes.setText("");
        ETdataLimite.setText("");
        CBdataLimite.setChecked(false);
    }

    private void abrirDatePicker() {
        LocalDate hoje = LocalDate.now();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),
                (view, year, month, dayOfMonth) -> {
                    LocalDate dataSelecionada = LocalDate.of(year, month + 1, dayOfMonth);
                    ETdataLimite.setText(dataSelecionada.toString());
                },
                hoje.getYear(),
                hoje.getMonthValue() - 1,
                hoje.getDayOfMonth()
        );

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private Date getDataLimite() {
        Date dataLimiteParaGuardar = null;
        String dataTxt = ETdataLimite.getText().toString().trim();

        if (dataTxt.isEmpty()) {
            Toast.makeText(getContext(), "Por favor, preencha a data limite.", Toast.LENGTH_SHORT).show();
            return null;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        sdf.setLenient(false);

        try {
            dataLimiteParaGuardar = sdf.parse(dataTxt);
            return dataLimiteParaGuardar;
        } catch (ParseException e) {
            Toast.makeText(getContext(), "Formato de data inválido. Use DD/MM/AAAA", Toast.LENGTH_SHORT).show();
            return null;
        }
    }
}