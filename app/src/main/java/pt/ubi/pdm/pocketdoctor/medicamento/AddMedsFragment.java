package pt.ubi.pdm.pocketdoctor.medicamento;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.CurrConsultFragment;
import pt.ubi.pdm.pocketdoctor.consulta.PrescreverMedsExamsFragment;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;

public class AddMedsFragment extends Fragment {
    private static final String ITEM_ID = "item_id";

    private String consultId;
    private ImageButton BTvoltar;
    private Spinner SPnomeMedicamento;
    private EditText ETnomeMedicamentoManual;

    private Spinner SPdosagem;

    private EditText ETinstrucoes;

    private AppCompatButton BTadicionarMedicamento;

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
        SPdosagem = view.findViewById(R.id.SPdosagem);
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

        //se selecionar algo no spinner entao poem esse nome no edit text
        //se so escrever no edit text nao faz nada
        //assim vamos buscar sempre da edittext mesmo que seja selecionado no spinner
        SPnomeMedicamento.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String itemSelecionado = parent.getItemAtPosition(position).toString();
                if (position > 0) {
                    ETnomeMedicamentoManual.setText(itemSelecionado);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        BTadicionarMedicamento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = ETnomeMedicamentoManual.getText().toString().trim();
                String dosagem = SPdosagem.getSelectedItem() != null ? SPdosagem.getSelectedItem().toString().trim() : "";
                String instrucoes = ETinstrucoes.getText().toString().trim();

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

                MedicamentosDosPacientes med1 = new MedicamentosDosPacientes();
                med1.setIdConsulta(consultId);
                med1.setNome(nome);
                med1.setDosagem(dosagem);
                med1.setInstrucoes(instrucoes);
                ConsultDBHelper.getInstance().adicionarMedicamento(med1, getContext());
            }
        });

        return view;
    }

    public String getNomeMedicamentoFinal() {
        return ETnomeMedicamentoManual.getText().toString().trim();
    }
}