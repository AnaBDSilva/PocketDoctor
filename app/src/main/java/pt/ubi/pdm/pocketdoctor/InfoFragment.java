package pt.ubi.pdm.pocketdoctor;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.hospital.HospitalAdapter;


public class InfoFragment extends Fragment {

    private MaterialAutoCompleteTextView dropdownDistrito;
    private InfoAdapter infoAdapter;
    private RecyclerView rvHospitaisInfo;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_info, container, false);

        dropdownDistrito = view.findViewById(R.id.dropdownDistrito);
        rvHospitaisInfo = view.findViewById(R.id.rvHospitaisInfo);

        rvHospitaisInfo.setLayoutManager(new LinearLayoutManager(requireContext()));

        // Inicializar adapter vazio
        infoAdapter = new InfoAdapter(new ArrayList<>());
        rvHospitaisInfo.setAdapter(infoAdapter);

        configurarDropdownDistritos();

        return view;
    }

    private void configurarDropdownDistritos() {

        String[] distritos = getResources().getStringArray(R.array.lista_distritos);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                distritos
        );

        dropdownDistrito.setAdapter(adapter);

        dropdownDistrito.setOnItemClickListener((parent, view, position, id) -> {
            String distritoSelecionado = parent.getItemAtPosition(position).toString();
            carregarHospitaisDistrito(distritoSelecionado);
        });
    }

    private void carregarHospitaisDistrito(String distrito) {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Hospital")
                .whereEqualTo("distrito", distrito)
                .get()
                .addOnSuccessListener(query -> {

                    List<Hospital> lista = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Hospital hospital = doc.toObject(Hospital.class);
                        if (hospital != null) lista.add(hospital);
                    }

                    infoAdapter.updateList(lista);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(requireContext(),
                                "Erro ao carregar hospitais: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show()
                );
    }
}

