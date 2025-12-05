package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;
import pt.ubi.pdm.pocketdoctor.database.HospitalDBHelper;

public class EditConsultFragment extends Fragment {
    private static final String ITEM_ID = "item_id";
    private ImageButton BTvoltar, BTeditar, BTcheck, BTcancelar;

    private Spinner SPcategoria;

    private TextView TVhorarioAtual;
    private EditText ETinfoAdicional;
    private MaterialButton BTguardar;
    private Boolean isEditing = false;
    private String originalText = "";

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

        BTvoltar = view.findViewById(R.id.BTvoltar);
        SPcategoria = view.findViewById(R.id.SPcategoria);
        TVhorarioAtual = view.findViewById(R.id.TVhorarioAtual);
        BTeditar = view.findViewById(R.id.BTeditar);
        ETinfoAdicional = view.findViewById(R.id.ETinfoAdicional);
        BTguardar = view.findViewById(R.id.BTguardar);
        BTcancelar = view.findViewById(R.id.BTcancelar);
        BTcheck = view.findViewById(R.id.BTconfirmar);

        toggleEditing(false);

        if (getArguments() != null) {
            String idConsulta = getArguments().getString(ITEM_ID);
            Log.d("EditConsultFragment", "ID da Consulta Recebido: " + idConsulta);
            LiveData<Consulta> consultaLiveData = ConsultDBHelper.getInstance().getConsult(idConsulta);
            consultaLiveData.observe(getViewLifecycleOwner(), new Observer<Consulta>() {
                @Override
                public void onChanged(Consulta consulta) {
                    if (consulta != null) {
                        originalText = consulta.getInfoAdicional();
                        ETinfoAdicional.setText(originalText);
                        TVhorarioAtual.setText(consulta.getHoraFormatada());
                        setSpinnerCategory(consulta.getCategoria());
                    }
                }
            });
        }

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

        BTeditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleEditing(true);
            }
        });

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

        BTcheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getArguments() != null) {
                    String idConsulta = getArguments().getString(ITEM_ID);
                    originalText = ETinfoAdicional.getText().toString();
                    ConsultDBHelper.getInstance().atualizarInfoAdicionalConsulta(idConsulta, originalText);
                }
                toggleEditing(false);
            }
        });

        return view;
    }

    private void toggleEditing(boolean edit) {
        this.isEditing = edit;

        if (isEditing) {
            ETinfoAdicional.setKeyListener(new EditText(getContext()).getKeyListener());
            changeButtonsToEdit(false);
        } else {
            ETinfoAdicional.setKeyListener(null);
            changeButtonsToEdit(true);       }
    }

    private void changeButtonsToEdit(boolean editing){
        if(!editing){
            BTeditar.setVisibility(View.GONE);
            BTcheck.setVisibility(View.VISIBLE);
            BTcancelar.setVisibility(View.VISIBLE);
        }else{
            BTeditar.setVisibility(View.VISIBLE);
            BTcheck.setVisibility(View.GONE);
            BTcancelar.setVisibility(View.GONE);
        }
    }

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
}