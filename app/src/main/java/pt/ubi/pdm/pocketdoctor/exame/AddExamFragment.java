package pt.ubi.pdm.pocketdoctor.exame;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.PrescreverMedsExamsFragment;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;
import pt.ubi.pdm.pocketdoctor.database.HospitalDBHelper;

public class AddExamFragment extends Fragment {
    private static final String ITEM_ID = "item_id";
    //esta hardcoded enquanto nao recebos ids
    private String consultId = "byzgue4n7kugADLGMqpr";
    private ImageButton BTvoltar;
    private Spinner SPtipoExame;
    private EditText ETjustificacao, ETinstrucoesExame;
    private Spinner SPexameEspecifico;
    private TextView TVexameEspecifico;
    private List<ExamesDisponiveis> allTiposExames = new ArrayList<>();

    private AppCompatButton BTadicionarExame;

    public AddExamFragment() {
        // Required empty public constructor
    }

    public static AddExamFragment newInstance(String itemId) {
        AddExamFragment fragment = new AddExamFragment();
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
        View view = inflater.inflate(R.layout.fragment_add_exam, container, false);

        //inicializacao de variaveis
        BTvoltar = view.findViewById(R.id.BTvoltar);
        SPtipoExame = view.findViewById(R.id.SPtipoExame);
        ETjustificacao = view.findViewById(R.id.ETjustificacao);
        ETinstrucoesExame = view.findViewById(R.id.ETinstrucoesExame);
        BTadicionarExame = view.findViewById(R.id.BTadicionarExame);
        SPexameEspecifico = view.findViewById(R.id.SPexameEspecifico);
        TVexameEspecifico = view.findViewById(R.id.TVexameEspecifico);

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

        //adicionar um exame para o paciente fazer
        BTadicionarExame.setOnClickListener(v -> {
            Object exameEspecifico = SPexameEspecifico.getSelectedItem();
            String exameEscolhido = (exameEspecifico != null) ? exameEspecifico.toString() : "";

            String tipoExame = SPtipoExame.getSelectedItem().toString();
            String justificacao = ETjustificacao.getText().toString().trim();
            String instrucoes = ETinstrucoesExame.getText().toString().trim();

            //verificaçoes de campos obrigatorios de ter num exame
            if (tipoExame.equals("Selecione um tipo de exame...")) {
                Toast.makeText(getContext(), "Por favor, selecione o tipo de exame.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (TextUtils.isEmpty(exameEscolhido)) {
                Toast.makeText(getContext(), "Por favor, selecione o exame específico.", Toast.LENGTH_SHORT).show();
                return;
            }

            //ir buscar os detalhes da consulta para poder por o id do paciente e do medico
            LiveData<Consulta> consultLiveData = ConsultDBHelper.getInstance().getConsult(consultId);
            consultLiveData.observe(getViewLifecycleOwner(), new Observer<Consulta>() {
                @Override
                public void onChanged(Consulta consulta) {
                    consultLiveData.removeObserver(this);

                    if (consulta != null) {
                        //inicializar um exame com os campos que criamos
                        Exame examePrescrito = new Exame();
                        examePrescrito.setIdConsulta(consultId);
                        examePrescrito.setIdPaciente(consulta.getIdPaciente());
                        examePrescrito.setIdMedico(consulta.getIdMedico());
                        examePrescrito.setTipoExame(exameEscolhido);
                        examePrescrito.setJustificacao(justificacao);
                        examePrescrito.setInstrucoes(instrucoes);
                        examePrescrito.setEstado("0");

                        HospitalDBHelper.getInstance().adicionarExame(examePrescrito, getContext());

                        Toast.makeText(getContext(), "Exame adicionado com sucesso!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                    } else {
                        Toast.makeText(getContext(), "Erro ao carregar dados da consulta.", Toast.LENGTH_SHORT).show();
                    }
                }
            });

        });

        //carregar os exames disponiveis na base de dados para dar a opcao ao medico
        LiveData<List<ExamesDisponiveis>> tiposExamesLiveData = HospitalDBHelper.getInstance().getAllExamsAvailable();
        tiposExamesLiveData.observe(getViewLifecycleOwner(), new Observer<List<ExamesDisponiveis>>() {
            @Override
            public void onChanged(List<ExamesDisponiveis> tipos) {
                if (tipos != null) {
                    //is buscar todos os tipos de exames a base de dados para uma list
                    allTiposExames = new ArrayList<>(tipos);
                    List<String> nomesTipos = new ArrayList<>();
                    nomesTipos.add("Selecione um tipo de exame...");

                    for (ExamesDisponiveis tipo : tipos) {
                        nomesTipos.add(tipo.getNomeTipo());
                    }

                    //inicializar o spinner com as categorias de exames existentes
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            Objects.requireNonNull(getContext()),
                            android.R.layout.simple_spinner_item,
                            nomesTipos
                    );

                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    SPtipoExame.setAdapter(adapter);
                }
            }
        });

        //quando selecionar um tipo de exame, mostrar o spinner que vai conter os exames especificos desse tipo
        SPtipoExame.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String tipoSelecionado = parent.getItemAtPosition(position).toString();

                //enquanto nao tiver selecionado um tipo nao mostrar nada
                if (tipoSelecionado.equals("Selecione um tipo de exame...")) {
                    SPexameEspecifico.setVisibility(View.GONE);
                    TVexameEspecifico.setVisibility(View.GONE);
                } else {
                    //verificar se o tipo existe na nossa lista
                    ExamesDisponiveis tipoEncontrado = null;
                    for (ExamesDisponiveis tipo : allTiposExames) {
                        if (tipo.getNomeTipo().equals(tipoSelecionado)) {
                            tipoEncontrado = tipo;
                            break;
                        }
                    }

                    //se existir ir buscar os exames especificos desse tipo
                    if (tipoEncontrado != null) {
                        List<String> exames = tipoEncontrado.getExames();

                        // inicializar o spinner com os tipos de exames daquele tipo disponivel
                        ArrayAdapter<String> adapterExames = new ArrayAdapter<>(
                                Objects.requireNonNull(getContext()),
                                android.R.layout.simple_spinner_item,
                                exames
                        );
                        adapterExames.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        SPexameEspecifico.setAdapter(adapterExames);

                        SPexameEspecifico.setVisibility(View.VISIBLE);
                        TVexameEspecifico.setVisibility(View.VISIBLE);
                    }
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        return view;
    }


    //limpar os campos quando adicionar mos um exame
    public void limparCampos() {
        SPtipoExame.setSelection(0);
        ETjustificacao.setText("");
        ETinstrucoesExame.setText("");
    }
}