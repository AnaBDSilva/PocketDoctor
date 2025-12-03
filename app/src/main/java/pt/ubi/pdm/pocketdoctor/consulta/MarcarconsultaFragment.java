package pt.ubi.pdm.pocketdoctor.consulta;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.HorarioAdapter;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.hospital.HospitalAdapter;
import pt.ubi.pdm.pocketdoctor.hospital.EspecialidadeAdapter;
import pt.ubi.pdm.pocketdoctor.hospital.Especialidades;
import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.utilizador.MedicoAdapter;
import pt.ubi.pdm.pocketdoctor.utilizador.Medico;


public class MarcarconsultaFragment extends Fragment {

    FusedLocationProviderClient fusedLocationClient;
    private HospitalAdapter hospitalAdapter;
    private EspecialidadeAdapter especialidadeAdapter;
    private MedicoAdapter medicoAdapter;
    private HorarioAdapter horarioAdapter;

    private String hospitalSelecionadoId;
    private static final double distanciaMAX = 5.0;//KM;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_marcarconsulta, container, false);



        RecyclerView rvHospitais = view.findViewById(R.id.rvHospitais);
        rvHospitais.setLayoutManager(new LinearLayoutManager(requireContext()));


        //Recyclevew dos hospitais
        hospitalAdapter = new HospitalAdapter(new ArrayList<>(), hospital -> {

            hospitalSelecionadoId = hospital.getId();
            carregarEspecialidadesDoHospital(hospital.getId());

            Toast.makeText(requireContext(),
                    "Selecionou: " + hospital.getNome(), Toast.LENGTH_SHORT).show();
        });

        rvHospitais.setAdapter(hospitalAdapter);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(getContext());
        pedirLocalizacao();


        //Recycleview das Especialidades
        RecyclerView rvEspecialidades = view.findViewById(R.id.rvEspecialidades);
        rvEspecialidades.setLayoutManager(new LinearLayoutManager(requireContext()));

        especialidadeAdapter = new EspecialidadeAdapter(new ArrayList<>(), especialidade -> {
            carregarMedicos(hospitalSelecionadoId, especialidade.getId());
            Toast.makeText(requireContext(),
                    "Selecionou especialidade: " + especialidade, Toast.LENGTH_SHORT).show();
        });
        rvEspecialidades.setAdapter(especialidadeAdapter);

        //Recycleview dos médicos
        RecyclerView rvMedicos = view.findViewById(R.id.rvMedicos);
        rvMedicos.setLayoutManager(new LinearLayoutManager(requireContext()));

        medicoAdapter= new MedicoAdapter(new ArrayList<>(), medico -> {
            Toast.makeText(requireContext(),
                "Selecionou médico: " + medico.getNome(), Toast.LENGTH_SHORT).show();
    });
    rvMedicos.setAdapter(medicoAdapter);

        //Recycleview dos Horários
        RecyclerView rvHorarios = view.findViewById(R.id.rvHorarios);
        rvHorarios.setLayoutManager(new LinearLayoutManager(requireContext()));

        horarioAdapter= new HorarioAdapter(new ArrayList<>(), horario -> {
            Toast.makeText(requireContext(),
                    "Selecionou médico: " + horario, Toast.LENGTH_SHORT).show();
        });
        rvHorarios.setAdapter(horarioAdapter);

        return view;
    }



    public static double calcularDistancia(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371; // Raio da Terra em KM
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2) * Math.sin(dLon/2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }

    private void pedirLocalizacao() {
        if (ActivityCompat.checkSelfPermission(getContext(),
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1010);
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {
                    if (location != null) {

                        Log.d("GPS", "LAT=" + location.getLatitude() + " LNG=" + location.getLongitude());

                        double userLat = location.getLatitude();
                        double userLng = location.getLongitude();
                        carregarHospitais(userLat, userLng);

                    } else {
                        Toast.makeText(getContext(), "Não foi possível obter localização", Toast.LENGTH_SHORT).show();
                    }
                });
    }


    //ir buscar hospitais
    private void carregarHospitais(double userLat, double userLng) {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Hospital")
                .get()
                .addOnSuccessListener(query -> {
                    List<Hospital> lista = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Hospital hospital = doc.toObject(Hospital.class);

                        if ( hospital != null) {
                            double distancia = calcularDistancia(userLat, userLng,  hospital.getLat(),  hospital.getLng());
                            hospital.setDistanciaKm(distancia);

                            if(distancia<= distanciaMAX){//filtrar hospitais
                                lista.add( hospital);
                            }


                        }
                    }

                    // Ordenar pela distância
                    Collections.sort(lista, Comparator.comparingDouble(Hospital::getDistanciaKm));

                    // Atualizar RecyclerView
                    hospitalAdapter.updateList(lista);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Erro ao carregar hospitais", Toast.LENGTH_SHORT).show()
                );
    }


    //buscar especialidades
    private void carregarEspecialidadesDoHospital(String hospitalId) {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Hospital")
                .document(hospitalId)
                .collection("Especialidades")
                .get()
                .addOnSuccessListener(query -> {

                    List<Especialidades> lista = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Especialidades especialidade = doc.toObject(Especialidades.class);
                        if (especialidade != null) lista.add(especialidade);
                    }

                    especialidadeAdapter.updateList(lista);

                })
                .addOnFailureListener(e -> {
                    Log.e("ESP", "Erro ao carregar especialidades", e);
                    Toast.makeText(requireContext(),
                            "Erro ao carregar especialidades deste hospital", Toast.LENGTH_SHORT).show();
                });
    }

    //buscar medicos bd

    private void carregarMedicos(String hospitalId, String especialidade) {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Medico")
                .whereEqualTo("especialidade", especialidade)
                .whereArrayContains("hospitais", hospitalId)
                .get()
                .addOnSuccessListener(query -> {
                    List<Medico> lista = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Medico m = doc.toObject(Medico.class);
                        if (m != null) lista.add(m);
                    }

                    Log.d("MED", "Encontrados: " + lista.size() + " médicos");

                    medicoAdapter.updateList(lista);
                })
                .addOnFailureListener(e ->
                        Log.e("MED", "Erro ao carregar médicos", e)
                );
    }




//buscar horarios do medico





}
