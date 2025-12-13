package pt.ubi.pdm.pocketdoctor.consulta;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.pm.PackageManager;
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

import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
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
import pt.ubi.pdm.pocketdoctor.utilizador.classes.Medico;


public class MarcarconsultaFragment extends Fragment {

    FusedLocationProviderClient fusedLocationClient;
    private HospitalAdapter hospitalAdapter;
    private EspecialidadeAdapter especialidadeAdapter;
    private MedicoAdapter medicoAdapter;
    private HorarioAdapter horarioAdapter;
    private String hospitalSelecionadoId;
    private String especialidadeSelecionadaId;
    private String horarioSelecionadoId;
    private LocalDate dataSelecionadaConsulta;

    private Medico medicoSelecionado;
    private RecyclerView rvHospitais, rvEspecialidades, rvMedicos, rvHorarios;
    private EditText escolherData;
    private TextView tvHospitais2, tvespecialida2, tvmedico2;
    private TextInputLayout tilData,tilCategorias;
    private TextInputEditText infoAdicional;
    private LinearLayout diasTrabalho;
    private MaterialCardView cardProximidade;
    private AutoCompleteTextView dropdownDistritos, dropdownCategorias;

    private AppCompatButton btnMarcarConsulta;

    private static final double distanciaMAX = 5.0;//KM;

    private Map<String, Integer> mapaMedicosEspecialidade = new HashMap<>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_marcarconsulta, container, false);

        tilData= view.findViewById(R.id.tilData);
        tilCategorias= view.findViewById(R.id.tilCategorias);
        escolherData = view.findViewById(R.id.escolherData);
        cardProximidade= view.findViewById(R.id.cardProximidade);
        rvHospitais = view.findViewById(R.id.rvHospitais);
        rvHospitais.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvEspecialidades = view.findViewById(R.id.rvEspecialidades);
        rvEspecialidades.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvMedicos = view.findViewById(R.id.rvMedicos);
        rvMedicos.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvHorarios = view.findViewById(R.id.rvHorarios);
        rvHorarios.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        dropdownDistritos = view.findViewById(R.id.dropdownDistrito);
        dropdownCategorias = view.findViewById(R.id.dropdownCategorias);
        infoAdicional = view.findViewById(R.id.infoAdicional);
        btnMarcarConsulta = view.findViewById(R.id.marcarConsulta);
        tvHospitais2 = view.findViewById(R.id.tvHospitais2);
        tvespecialida2 = view.findViewById(R.id.tvespecialida2);
        tvmedico2= view.findViewById(R.id.tvmedico2);



        //ao abrir o fragment
        tilData.setVisibility(View.GONE);
        tilCategorias.setVisibility(View.GONE);
        infoAdicional.setVisibility(View.GONE);
        btnMarcarConsulta.setVisibility(View.GONE);



        //Recyclevew dos hospitais
        hospitalAdapter = new HospitalAdapter(new ArrayList<>(), hospital -> {
            resetAposHospital();
            tvHospitais2.setVisibility(View.GONE);
            tvespecialida2.setVisibility(View.GONE);


            diasTrabalho = view.findViewById(R.id.DiasCards);
            diasTrabalho.removeAllViews();

            hospitalSelecionadoId = hospital.getId();
            carregarEspecialidadesDoHospital(hospital.getId());

            Toast.makeText(requireContext(),
                    "Selecionou: " + hospital.getNome(), Toast.LENGTH_SHORT).show();
        });

        rvHospitais.setAdapter(hospitalAdapter);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(getContext());
        pedirLocalizacao();


        //Recycleview das Especialidades
        especialidadeAdapter = new EspecialidadeAdapter(new ArrayList<>(), especialidade -> {
            especialidadeSelecionadaId = especialidade.getId();
            resetAposEspecialidade();
            tvmedico2.setVisibility(View.GONE);

            diasTrabalho = view.findViewById(R.id.DiasCards);
            diasTrabalho.removeAllViews();

            carregarMedicos(hospitalSelecionadoId, especialidade.getId());
            Toast.makeText(requireContext(),
                    "Selecionou especialidade: " + especialidade.getNome(), Toast.LENGTH_SHORT).show();
        });
        rvEspecialidades.setAdapter(especialidadeAdapter);


        //Recycleview dos médicos
        medicoAdapter = new MedicoAdapter(new ArrayList<>(), medico -> {
            resetAposMedico();
            medicoSelecionado = medico;


            Toast.makeText(requireContext(),
                    "Selecionou médico: " + medico.getNome(), Toast.LENGTH_SHORT).show();

            //Obter o container onde os cards serão colocados
            diasTrabalho = view.findViewById(R.id.DiasCards);
            diasTrabalho.removeAllViews(); // limpar antes de adicionar novos

            //Obter o mapa dos horários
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

                // formatar de segunda para Segunda
                String diaFormatado = dia.substring(0, 1).toUpperCase() + dia.substring(1).toLowerCase();
                tvDia.setText(diaFormatado);

                diasTrabalho.addView(card);
            }
        });
        rvMedicos.setAdapter(medicoAdapter);

        //Recycleview dos Horários
        horarioAdapter = new HorarioAdapter(new ArrayList<>(), horario -> {
            horarioSelecionadoId = horario;

            tilCategorias.setVisibility(View.VISIBLE);
            infoAdicional.setVisibility(View.VISIBLE);
            btnMarcarConsulta.setVisibility(View.VISIBLE);

            Toast.makeText(requireContext(),
                    "Selecionou a hora: " + horario, Toast.LENGTH_SHORT).show();
        });
        rvHorarios.setAdapter(horarioAdapter);


        //Escolher data da consulta
        escolherData.setOnClickListener(v -> abrirDatePicker());

       //filtrar por proximidade
        cardProximidade.setOnClickListener(v->{
           pedirLocalizacao();

                });


        //Filtrar por distrito
        String[] distritos = getResources().getStringArray(R.array.lista_distritos);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                distritos

        );

        dropdownDistritos.setAdapter(adapter);
        //Quando o utilizador escolhe um distrito
        dropdownDistritos.setOnItemClickListener((parent, view1, position, id) -> {

            String distritoSelecionado = parent.getItemAtPosition(position).toString();
            hospitalAdapter.setMostrarDistancia(false); //desaparece a texview da distancia

            carregarHospitaisDistrito(distritoSelecionado);
        });

        //Dropdown categorias
        String[] categorias = getResources().getStringArray(R.array.categorias2);
        ArrayAdapter<String> adapterCategorias = new ArrayAdapter<>(
                requireContext(),
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                categorias

        );
        dropdownCategorias.setAdapter(adapterCategorias);

       //Botão marcar consulta
        btnMarcarConsulta.setOnClickListener(v -> {

            if (hospitalSelecionadoId==null || especialidadeSelecionadaId==null
                    || medicoSelecionado == null || horarioSelecionadoId==null|| dataSelecionadaConsulta == null) {

                Toast.makeText(requireContext(),
                        "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show();
                return;
            }

            guardarConsulta(horarioSelecionadoId);

        });

        return view;
    }



    public static double calcularDistancia(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371; // Raio da Terra em KM
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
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

                        if (hospital != null) {
                            double distancia = calcularDistancia(userLat, userLng, hospital.getLat(), hospital.getLng());
                            hospital.setDistanciaKm(distancia);

                            if (distancia <= distanciaMAX) {//filtrar hospitais por ditancia
                                lista.add(hospital);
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

                        if (hospital != null) {
                            lista.add(hospital);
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

                    carregarNumMedicosPorEspecialidade(hospitalId, especialidades);
                })
                .addOnFailureListener(e -> {
                    Log.e("ESP", "Erro ao carregar", e);
                    Toast.makeText(requireContext(),
                            "Erro ao carregar especialidades", Toast.LENGTH_SHORT).show();
                });
    }


    //buscar medicos bd

    private void carregarMedicos(String hospitalId, String especialidadeId) {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Medico")
                .whereEqualTo("especialidade", especialidadeId)   // <-- correto
                .whereArrayContains("hospitais", hospitalId)
                .get()
                .addOnSuccessListener(query -> {

                    List<Medico> listaFinal = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {

                        Medico medico = doc.toObject(Medico.class);
                        if (medico == null) continue;

                        String medicoId = doc.getId();
                        medico.setId(medicoId);

                        // buscar o nome da especialidade
                        db.collection("Hospital")
                                .document(hospitalId)
                                .collection("Especialidades")
                                .document(especialidadeId)
                                .get()
                                .addOnSuccessListener(espDoc -> {

                                    if (espDoc.exists()) {
                                        String nomeEsp = espDoc.getString("nome");
                                        medico.setEspecialidadeNome(nomeEsp); //
                                    }

                                    listaFinal.add(medico);

                                    if (listaFinal.size() == query.size()) {
                                        medicoAdapter.updateList(listaFinal);
                                    }
                                });
                    }
                })
                .addOnFailureListener(e ->
                        Log.e("MED", "Erro ao carregar médicos", e)
                );
    }






//buscar horarios do medico

    private void abrirDatePicker() {
        LocalDate hoje = LocalDate.now();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                getContext(),
                (view, year, month, dayOfMonth) -> {

                    // Criar LocalDate corretamente
                    LocalDate dataSelecionada = LocalDate.of(year, month + 1, dayOfMonth);

                    // Processar e carregar horas
                    horarioAdapter.limparSelecao();
                    processarDataSelecionada(dataSelecionada);
                    escolherData.setText(dataSelecionada.toString());
                },
                hoje.getYear(),
                hoje.getMonthValue() - 1,
                hoje.getDayOfMonth()
        );

        //impede escolher datas passadas
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

        datePickerDialog.show();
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

        escolherData.setText(data.toString());
        dataSelecionadaConsulta = data;

        if (medicoSelecionado == null) {
            Toast.makeText(requireContext(),
                    "Selecione um médico primeiro.", Toast.LENGTH_SHORT).show();
            return;
        }

        String diaSemana = obterDiaDaSemana(data);
        List<String> horasOriginais = obterHorasDoMedico(diaSemana);

        if (horasOriginais == null || horasOriginais.isEmpty()) {
            horarioAdapter.updateList(new ArrayList<>());
            Toast.makeText(requireContext(),
                    "O médico não atende neste dia.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        List<String> horasDisponiveis = new ArrayList<>(horasOriginais);
        // Filtrar horas passadas + antecedência mínima de 2 horas
        if (data.equals(LocalDate.now())) {

            List<String> horasValidas = new ArrayList<>();

            LocalTime agora = LocalTime.now();
            LocalTime margemMinima = agora.plusHours(2); // marcar com uma anticipação DE 2 horas

            for (String hora : horasDisponiveis) {
                LocalTime horaConsulta = LocalTime.parse(hora);

                // só aceita horas DEPOIS da margem mínima
                if (horaConsulta.isAfter(margemMinima)) {
                    horasValidas.add(hora);
                }
            }

            horasDisponiveis.clear();
            horasDisponiveis.addAll(horasValidas);
        }



        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("Consultas")
                .whereEqualTo("idMedico", medicoSelecionado.getId())
                .whereEqualTo("dataDia", data.toString())   // filtro seguro e rápido
                .get()
                .addOnSuccessListener(query -> {

                    List<String> horasOcupadas = new ArrayList<>();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        String hora = doc.getString("hora");
                        if (hora != null) horasOcupadas.add(hora);
                    }

                    horarioAdapter.updateListComHorasOcupadas(horasDisponiveis, horasOcupadas);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(requireContext(),
                            "Erro ao carregar horários ocupados",
                            Toast.LENGTH_SHORT).show();
                    Log.e("FIRESTORE", "Erro consulta horários", e);
                });
    }



    private String obterDiaDaSemana(LocalDate data) {
        switch (data.getDayOfWeek()) {
            case MONDAY:
                return "segunda";
            case TUESDAY:
                return "terça";
            case WEDNESDAY:
                return "quarta";
            case THURSDAY:
                return "quinta";
            case FRIDAY:
                return "sexta";
            case SATURDAY:
                return "sábado";
            case SUNDAY:
                return "domingo";
        }
        return "";
    }

    private void guardarConsulta(String horaSelecionada) {

        if (medicoSelecionado == null || hospitalSelecionadoId == null || dataSelecionadaConsulta == null) {
            Toast.makeText(getContext(), "Faltam dados para marcar consulta", Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseAuth auth = FirebaseAuth.getInstance();

        String dataDia = dataSelecionadaConsulta.toString();

        // Criar timestam- melhor para ordenar as consultas
        LocalDateTime ldt = dataSelecionadaConsulta.atTime(LocalTime.parse(horaSelecionada));
        Instant instant = ldt.atZone(ZoneId.systemDefault()).toInstant();
        Date dataTimestamp = Date.from(instant);

        // Verificar duplicação usando STRING
        db.collection("Consultas")
                .whereEqualTo("idMedico", medicoSelecionado.getId())
                .whereEqualTo("dataDia", dataDia)
                .whereEqualTo("hora", horaSelecionada)
                .get()
                .addOnSuccessListener(query -> {

                    if (!query.isEmpty()) {
                        Toast.makeText(getContext(),
                                "Este horário já foi marcado por outro paciente.",
                                Toast.LENGTH_LONG).show();
                        return;
                    }

                    // Criar consulta
                    Map<String, Object> consulta = new HashMap<>();
                    consulta.put("idMedico",  medicoSelecionado.getId());
                    consulta.put("idHospital", hospitalSelecionadoId);
                    consulta.put("idEspecialidade", medicoSelecionado.getEspecialidade());
                    consulta.put("data", dataTimestamp);      // timestamp
                    consulta.put("dataDia", dataSelecionadaConsulta.toString());  //hora guardado em tipo string       // "2025-12-10"
                    consulta.put("hora", horaSelecionada);
                    consulta.put("idPaciente", auth.getCurrentUser().getUid());
                    consulta.put("categoria", dropdownCategorias.getText().toString());
                    consulta.put("estado", "marcada");
                    consulta.put("infoAdicional", infoAdicional.getText().toString());
                    consulta.put("comentarioMedico", "");


                    // Guardar no Firestore
                    db.collection("Consultas")
                            .add(consulta)
                            .addOnSuccessListener(docRef -> {
                                Toast.makeText(getContext(),
                                        "Consulta marcada com sucesso!",
                                        Toast.LENGTH_LONG).show();
                                restaurarVisual();
                            })
                            .addOnFailureListener(e ->
                                    Toast.makeText(getContext(),
                                            "Erro ao guardar consulta",
                                            Toast.LENGTH_SHORT).show());
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(),
                                "Erro ao verificar disponibilidade",
                                Toast.LENGTH_SHORT).show());
    }


    private void restaurarVisual() {

        // limpar variáveis internas
        hospitalSelecionadoId = null;
        especialidadeSelecionadaId = null;
        medicoSelecionado = null;
        horarioSelecionadoId = null;
        dataSelecionadaConsulta = null;

        // limpar data
        escolherData.setText("");

        // limpar listas visuais
        especialidadeAdapter.updateList(new ArrayList<>());
        medicoAdapter.updateList(new ArrayList<>());
        horarioAdapter.updateList(new ArrayList<>());

        // limpar seleção dos hospitas, especialidade,etc.
        hospitalAdapter.limparSelecao();
        especialidadeAdapter.limparSelecao();
        medicoAdapter.limparSelecao();
        horarioAdapter.limparSelecao();
        dropdownCategorias.setText("");
        tilData.setVisibility(View.GONE);
        tilCategorias.setVisibility(View.GONE);
        infoAdicional.setVisibility(View.GONE);
        btnMarcarConsulta.setVisibility(View.GONE);
        infoAdicional.setText("");

        // limpar os cards dos dias disponiveis
        if (diasTrabalho != null) {
            diasTrabalho.removeAllViews();
        }

        Toast.makeText(requireContext(),
                "Pode marcar outra consulta.",
                Toast.LENGTH_SHORT).show();
    }

    private void carregarNumMedicosPorEspecialidade(String hospitalId, List<Especialidades> especialidades) {
        mapaMedicosEspecialidade.clear();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        for (Especialidades esp : especialidades) {
            db.collection("Medico")
                    .whereEqualTo("especialidade", esp.getId())
                    .whereArrayContains("hospitais", hospitalId)
                    .get()
                    .addOnSuccessListener(query -> {
                        mapaMedicosEspecialidade.put(esp.getId(), query.size());
                        especialidadeAdapter.atualizarMedicos(mapaMedicosEspecialidade);
                    });
        }

    }
    private void resetAposHospital() {
        especialidadeSelecionadaId = null;
        medicoSelecionado = null;
        horarioSelecionadoId = null;
        dataSelecionadaConsulta = null;

        escolherData.setText("");
        infoAdicional.setText("");

        // Limpar listas visuais
        especialidadeAdapter.updateList(new ArrayList<>());
        medicoAdapter.updateList(new ArrayList<>());
        horarioAdapter.updateList(new ArrayList<>());

        especialidadeAdapter.limparSelecao();
        medicoAdapter.limparSelecao();
        horarioAdapter.limparSelecao();

        tilData.setVisibility(View.GONE);
        tilCategorias.setVisibility(View.GONE);
        infoAdicional.setVisibility(View.GONE);
        btnMarcarConsulta.setVisibility(View.GONE);

        if (diasTrabalho != null) diasTrabalho.removeAllViews();
    }
    private void resetAposEspecialidade() {
        medicoSelecionado = null;
        horarioSelecionadoId = null;
        dataSelecionadaConsulta = null;

        escolherData.setText("");
        infoAdicional.setText("");

        medicoAdapter.updateList(new ArrayList<>());
        horarioAdapter.updateList(new ArrayList<>());

        medicoAdapter.limparSelecao();
        horarioAdapter.limparSelecao();

        tilData.setVisibility(View.GONE);
        tilCategorias.setVisibility(View.GONE);
        infoAdicional.setVisibility(View.GONE);
        btnMarcarConsulta.setVisibility(View.GONE);

        if (diasTrabalho != null) diasTrabalho.removeAllViews();
    }
    private void resetAposMedico() {
        horarioSelecionadoId = null;
        dataSelecionadaConsulta = null;

        escolherData.setText("");
        infoAdicional.setText("");

        horarioAdapter.updateList(new ArrayList<>());
        horarioAdapter.limparSelecao();

        tilData.setVisibility(View.VISIBLE);
        tilCategorias.setVisibility(View.GONE);
        infoAdicional.setVisibility(View.GONE);
        btnMarcarConsulta.setVisibility(View.GONE);

        if (diasTrabalho != null) diasTrabalho.removeAllViews();
    }



}
