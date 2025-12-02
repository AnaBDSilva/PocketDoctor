package pt.ubi.pdm.pocketdoctor.consulta;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.pm.PackageManager;
import android.hardware.biometrics.BiometricManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.common.util.Strings;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.Horario;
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
    private Medico medicoSelecionado;
    private RecyclerView rvHospitais,rvEspecialidades,rvMedicos,rvHorarios;
    private EditText escolherData;
    private LinearLayout  diasTrabalho;
    private MaterialCardView cardProximidade, cardDistrito;
    private AutoCompleteTextView dropdownDistritos, dropdownCategorias;

    private LocalDate dataSelecionadaConsulta;
    private static final double distanciaMAX = 5.0;//KM;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_marcarconsulta, container, false);



        rvHospitais = view.findViewById(R.id.rvHospitais);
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
        rvEspecialidades = view.findViewById(R.id.rvEspecialidades);
        rvEspecialidades.setLayoutManager(new LinearLayoutManager(requireContext()));

        especialidadeAdapter = new EspecialidadeAdapter(new ArrayList<>(), especialidade -> {
            carregarMedicos(hospitalSelecionadoId, especialidade.getId());
            Toast.makeText(requireContext(),
                    "Selecionou especialidade: " + especialidade, Toast.LENGTH_SHORT).show();
        });
        rvEspecialidades.setAdapter(especialidadeAdapter);

        //Recycleview dos médicos
        rvMedicos = view.findViewById(R.id.rvMedicos);
        rvMedicos.setLayoutManager(new LinearLayoutManager(requireContext()));

        medicoAdapter= new MedicoAdapter(new ArrayList<>(), medico -> {
            medicoSelecionado = medico;
            Toast.makeText(requireContext(),
                "Selecionou médico: " + medico.getNome(), Toast.LENGTH_SHORT).show();

            //Obter o container onde os cards serão colocados
            diasTrabalho = view.findViewById(R.id.DiasCards);
            diasTrabalho.removeAllViews(); // limpar antes de adicionar novos

            //Obter o mapa de horários
            Map<String, Horario> mapa = medico.getHorarios();
            if (mapa == null) return;

            Horario horario = mapa.get(hospitalSelecionadoId);
            if (horario == null || horario.dias == null) return;

            //Criar um card para cada dia da semana que o médico trabalha
            for (String dia : horario.dias.keySet()) {

                // inflar layout do CardView
                View card = LayoutInflater.from(requireContext())
                        .inflate(R.layout.item_dia, diasTrabalho, false);

                TextView tvDia = card.findViewById(R.id.tvDiaCard);

                // formatar "segunda" -> "Segunda"
                String diaFormatado = dia.substring(0,1).toUpperCase() + dia.substring(1).toLowerCase();
                tvDia.setText(diaFormatado);

                diasTrabalho.addView(card);
            }
    });
    rvMedicos.setAdapter(medicoAdapter);

        //Recycleview dos Horários
        rvHorarios = view.findViewById(R.id.rvHorarios);
        rvHorarios.setLayoutManager(new GridLayoutManager(requireContext(),3));

        horarioAdapter= new HorarioAdapter(new ArrayList<>(), horario -> {
            Toast.makeText(requireContext(),
                    "Selecionou médico: " + horario, Toast.LENGTH_SHORT).show();
        });
        rvHorarios.setAdapter(horarioAdapter);


        //Escolher data da consulta
        escolherData = view.findViewById(R.id.escolherData);
        escolherData.setOnClickListener(v -> abrirDatePicker());


        cardProximidade= view.findViewById(R.id.cardProximidade);
        cardDistrito= view.findViewById(R.id.cardDistrito);


        cardProximidade.setOnClickListener(v->{
           pedirLocalizacao();

                });


        //Filtrar por distrito
        dropdownDistritos= view.findViewById(R.id.dropdownDistritos);
        String[] distritos= getResources().getStringArray(R.array.lista_distritos);
        ArrayAdapter<String> adapter= new ArrayAdapter<>(
                requireContext(),
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                distritos

        );

        dropdownDistritos.setAdapter(adapter);
        //Quando o utilizador escolhe um distrito
        dropdownDistritos.setOnItemClickListener((parent, view1, position, id) -> {

            String distritoSelecionado = parent.getItemAtPosition(position).toString();

            carregarHospitaisDistrito(distritoSelecionado);
        });

        /*dropdownCategorias=view.findViewById(R.id.dropdownCategorias);
        String[] categorias= getResources().getStringArray(R.array.categorias);
        ArrayAdapter<String> adapterCategorias= new ArrayAdapter<>(
                requireContext(),
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                categorias

        );
        dropdownCategorias.setAdapter(adapterCategorias);*/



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
                        carregarHospitaisProximidade(userLat, userLng);

                    } else {
                        Toast.makeText(getContext(), "Não foi possível obter localização", Toast.LENGTH_SHORT).show();
                    }
                });
    }


    //ir buscar hospitais
    private void carregarHospitaisProximidade(double userLat, double userLng) {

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

                            if(distancia<= distanciaMAX){//filtrar hospitais por ditancia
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
    private void carregarHospitaisDistrito(String distrito) {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Hospital")
                .whereEqualTo("distrito", distrito)
                .get()
                .addOnSuccessListener(query -> {
                    List<Hospital> lista = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Hospital hospital = doc.toObject(Hospital.class);

                        if ( hospital != null) {
                            lista.add( hospital);
                        }
                    }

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

                    List<Especialidades> especialidades = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Especialidades especialidade = doc.toObject(Especialidades.class);
                        if (especialidade != null) especialidades.add(especialidade);
                    }

                    especialidadeAdapter.updateList(especialidades);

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
                    List<Medico> medicos = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        Medico medico = doc.toObject(Medico.class);
                        if (medico != null) medicos.add(medico);
                    }

                    Log.d("MED", "Encontrados: " + medicos.size() + " médicos");

                    medicoAdapter.updateList(medicos);
                })
                .addOnFailureListener(e ->
                        Log.e("MED", "Erro ao carregar médicos", e)
                );
    }




//buscar horarios do medico

    private void abrirDatePicker() {
        LocalDate hoje = LocalDate.now();

        DatePickerDialog datePicker = new DatePickerDialog(
                requireContext(),
                (view, ano, mes, dia) -> {
                    LocalDate dataSelecionada = LocalDate.of(ano, mes + 1, dia);
                    processarDataSelecionada(dataSelecionada);
                },
                hoje.getYear(), hoje.getMonthValue() - 1, hoje.getDayOfMonth()
        );

        datePicker.show();
    }

    private List<String> obterHorasDoMedico(String diaSemana) {

        if (medicoSelecionado == null || hospitalSelecionadoId == null)
            return null;

        Map<String, Horario> mapa = medicoSelecionado.getHorarios();
        if (mapa == null) return null;

        Horario horarioNoHospital = mapa.get(hospitalSelecionadoId);
        if (horarioNoHospital == null) return null;

        if (horarioNoHospital.dias == null) return null;

        return horarioNoHospital.dias.get(diaSemana.toLowerCase());
    }
private void processarDataSelecionada(LocalDate data) {

    EditText escolherData = getView().findViewById(R.id.escolherData);
    escolherData.setText(data.toString());

    dataSelecionadaConsulta = data;

    if (medicoSelecionado == null) {
        Toast.makeText(requireContext(),
                "Selecione um médico primeiro.", Toast.LENGTH_SHORT).show();
        return;
    }

    String diaSemana = obterDiaDaSemana(data);

    List<String> horas = obterHorasDoMedico(diaSemana);

    if (horas == null || horas.isEmpty()) {
        horarioAdapter.updateList(new ArrayList<>());
        Toast.makeText(requireContext(),
                "O médico não atende neste dia.",
                Toast.LENGTH_SHORT).show();
        return;
    }

    horarioAdapter.updateList(horas);
}

    private String obterDiaDaSemana(LocalDate data) {
        switch (data.getDayOfWeek()) {
            case MONDAY: return "segunda";
            case TUESDAY: return "terca";
            case WEDNESDAY: return "quarta";
            case THURSDAY: return "quinta";
            case FRIDAY: return "sexta";
            case SATURDAY: return "sabado";
            case SUNDAY: return "domingo";
        }
        return "";
    }




}
