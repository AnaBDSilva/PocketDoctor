package pt.ubi.pdm.pocketdoctor.consulta;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.hospital.HospitalAdapter;
import pt.ubi.pdm.pocketdoctor.R;


public class MarcarconsultaFragment extends Fragment {

    private String MAPS_API_KEY;
    private HospitalAdapter hospitalAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_marcarconsulta, container, false);

        MAPS_API_KEY = getString(R.string.maps_api_key);

        RecyclerView rv = view.findViewById(R.id.rvHospitais);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        hospitalAdapter = new HospitalAdapter(new ArrayList<>(), hospital -> {
            Toast.makeText(requireContext(),
                    "Selecionou: " + hospital.getNome(), Toast.LENGTH_SHORT).show();
        });

        rv.setAdapter(hospitalAdapter);

        //ir buscar hospitais

        return view;
    }
}
