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

import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.hospital.HospitalAdapter;
import pt.ubi.pdm.pocketdoctor.hospital.EspecialidadeAdapter;
import pt.ubi.pdm.pocketdoctor.hospital.Especialidades;
import pt.ubi.pdm.pocketdoctor.R;


public class MarcarconsultaFragment extends Fragment {

    FusedLocationProviderClient fusedLocationClient;
    private HospitalAdapter hospitalAdapter;
    private EspecialidadeAdapter especialidadeAdapter;
    private static final double distanciaMAX = 5.0;//KM;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_marcarconsulta, container, false);



        RecyclerView rvHospitais = view.findViewById(R.id.rvHospitais);
        rvHospitais.setLayoutManager(new LinearLayoutManager(requireContext()));



        hospitalAdapter = new HospitalAdapter(new ArrayList<>(), hospital -> {
            carregarEspecialidadesDoHospital(hospital.getId());
            Toast.makeText(requireContext(),
                    "Selecionou: " + hospital.getNome(), Toast.LENGTH_SHORT).show();
        });

        rvHospitais.setAdapter(hospitalAdapter);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(getContext());
        pedirLocalizacao();

        RecyclerView rvEspecialidades = view.findViewById(R.id.rvEspecialidades);
        rvEspecialidades.setLayoutManager(new LinearLayoutManager(requireContext()));

        especialidadeAdapter = new EspecialidadeAdapter(new ArrayList<>(), especialidade -> {
            Toast.makeText(requireContext(),
                    "Selecionou especialidade: " + especialidade, Toast.LENGTH_SHORT).show();
        });
        rvEspecialidades.setAdapter(especialidadeAdapter);

        carregarIconesEspecialidades();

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



//corrsponder cada icone a uma especialidade
private void carregarIconesEspecialidades() {

    FirebaseFirestore db = FirebaseFirestore.getInstance();

    // MAPA ESPECIALIDADE -> URL ÍCONE
    Map<String, String> icones = new HashMap<>();
    icones.put("cardiologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/coracao.png?alt=media&token=49fd06f5-ebaa-44da-ad5e-444b333869b0");
    icones.put("cirurgia_geral", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cirurgia.png?alt=media&token=2e75ac7c-7654-460d-a92d-1f1f577fd80c");
    icones.put("dermatologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/dermatologista.png?alt=media&token=c5ec882f-4389-4f81-9d82-5bef32146e3b");
    icones.put("endocrinologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/endocrinologia.png?alt=media&token=177ca20f-45ab-4f87-b65c-6f1a11b8df78");
    icones.put("ginecologia-obstetrícia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/feto.png?alt=media&token=12728984-18e3-4130-a248-3070a1c1d37e");
    icones.put("medicina_interna", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/orgaos.png?alt=media&token=72f29160-fad2-4c79-9950-3f5de5ee8487");
    icones.put("neurologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/neurologia.png?alt=media&token=b5f07245-e413-4d99-97a5-a4573d20c788");
    icones.put("oftalmologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/oftalmologia.png?alt=media&token=89442e59-b0e2-44e9-bd70-feb4be3c8ff4");
    icones.put("oncologia_médica", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/oncologia.png?alt=media&token=b05cce02-269a-4bd8-b946-ea42b3f815f0");
    icones.put("ortopedia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/ortopedia.png?alt=media&token=e9b59e12-a9f5-401f-99aa-3b434f675fa8");
    icones.put("pediatria", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/pediatria.png?alt=media&token=68398649-6576-45c0-997e-af8adb95e226");
    icones.put("anestesiologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/anestesiologia.png?alt=media&token=b8dc3007-8c9d-4f24-8ff9-c8136679751f");
    icones.put("urologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/urologia.png?alt=media&token=df733308-7b3e-4e02-b831-c0100631466b");
    icones.put("hematologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/sangue.png?alt=media&token=dd7f11ca-59ca-4254-af32-7676ad307044");
    icones.put("pneumologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/pneumologia.png?alt=media&token=7c3135a0-0e3b-4e9b-875d-d2e15974bebf");
    icones.put("psicologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/psicologia.png?alt=media&token=ac5e2f00-f27d-49bf-b927-0ffb16d6edc7");
    icones.put("psiquiatria", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/saude-mental.png?alt=media&token=a11c977a-d42c-43df-85eb-10febb43b056");
    icones.put("otorrinolaringologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/otorrinolaringologia.png?alt=media&token=1e6cde6f-b6dd-418f-b5af-04e0db8878f3");
    icones.put("imagiologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/imagiologia.png?alt=media&token=9b4d1051-499a-4701-8973-ecbc8b2a71c2");
    icones.put("gastrenterologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/estomago.png?alt=media&token=4b35f979-e62f-4746-b685-acd14a3b1e47");
    icones.put("medicina_geral", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cuidados-de-saude.png?alt=media&token=204b24d3-ca3c-4529-908a-7c9b96c44fa5");
    icones.put("neurocirurgia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/neurocirurgia.png?alt=media&token=4fcf9693-ae5e-46ff-90a0-077ee5c3bffc");
    icones.put("genética_médica", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/dna.png?alt=media&token=3939e40c-43b7-4c86-955b-cd8f12461ab7");
    icones.put("cirurgia_plástica", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cirurgia-plastica.png?alt=media&token=d6d2b8f9-6448-4936-9c68-49d7a10a8d85");
    icones.put("cirurgia_cardiaca", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/cirurgia-cardiaca.png?alt=media&token=683d005d-11d4-41b5-b01f-1c0945c22fa9");
    icones.put("estomatologia", "https://firebasestorage.googleapis.com/v0/b/pocketdoctor-5153d.firebasestorage.app/o/dentista.png?alt=media&token=75aa1828-ae08-45f8-8224-5ea7a37690bb");



    db.collection("Hospital")
            .get()
            .addOnSuccessListener(hospitais -> {

                for (DocumentSnapshot hospitalDoc : hospitais) {

                    String hospitalId = hospitalDoc.getId();

                    db.collection("Hospital")
                            .document(hospitalId)
                            .collection("Especialidades")
                            .get()
                            .addOnSuccessListener(esps -> {

                                for (DocumentSnapshot espDoc : esps) {

                                    String espId = espDoc.getId(); // ex: "cardiologia"

                                    if (icones.containsKey(espId)) {

                                        String url = icones.get(espId);

                                        db.collection("Hospital")
                                                .document(hospitalId)
                                                .collection("Especialidades")
                                                .document(espId)
                                                .update("iconUrl", url)
                                                .addOnSuccessListener(a ->
                                                        Log.d("ICONES", hospitalId + " / " + espId + " -> OK")
                                                )
                                                .addOnFailureListener(e ->
                                                        Log.e("ICONES", "Erro em " + espId, e)
                                                );
                                    }
                                }
                            });
                }

                Toast.makeText(getContext(), "Ícones atualizados com sucesso!", Toast.LENGTH_LONG).show();
            });
}



}
