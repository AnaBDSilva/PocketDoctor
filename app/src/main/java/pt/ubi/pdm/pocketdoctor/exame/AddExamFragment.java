package pt.ubi.pdm.pocketdoctor.exame;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.PrescreverMedsExamsFragment;

public class AddExamFragment extends Fragment {
    private static final String ITEM_ID = "item_id";

    private String consultId;
    private ImageButton BTvoltar;
    private Spinner SPtipoExame;
    private EditText ETjustificacao, ETinstrucoesExame;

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

        BTvoltar = view.findViewById(R.id.BTvoltar);
        SPtipoExame = view.findViewById(R.id.SPtipoExame);
        ETjustificacao = view.findViewById(R.id.ETjustificacao);
        ETinstrucoesExame = view.findViewById(R.id.ETinstrucoesExame);
        BTadicionarExame = view.findViewById(R.id.BTadicionarExame);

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

        return view;
    }
}