package pt.ubi.pdm.pocketdoctor.historico;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.medicamento.MedicamentosDosPacientes;

public class HistoryMedicoFragment extends Fragment {

    private RecyclerView recycler;
    private FirebaseFirestore db;

    private String tipoUser;
    private String idUser; // AGORA STRING

    private List<Consulta> consultas = new ArrayList<>();
    private List<Exame> exames = new ArrayList<>();
    private List<MedicamentosDosPacientes> medicamentosDosPacientes = new ArrayList<>();

    private Map<String, String> nomeMedicos = new HashMap<>();
    private Map<String, String> nomePacientes = new HashMap<>();
    private Map<String, String> nomeHospitais = new HashMap<>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_history_paciente, container, false);
        recycler = view.findViewById(R.id.recyclerHistorico);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        db = FirebaseFirestore.getInstance();


        SharedPreferences prefs = getActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);
        FirebaseAuth auth = FirebaseAuth.getInstance();

        tipoUser = prefs.getString("tipo", "PACIENTE");
        idUser = auth.getCurrentUser().getUid();

        if (idUser.isEmpty()) {
            Toast.makeText(getContext(), "Erro: utilizador não encontrado", Toast.LENGTH_SHORT).show();
            return view;
        }


        carregarHospitais();
        carregarMedicos();
        carregarPacientes();


        if (tipoUser.equals("MEDICO")) {
            carregarConsultasMedico();
        } else {
            carregarConsultasPaciente();
        }

        return view;
    }



    private void carregarHospitais() {
        db.collection("Hospital")
                .get()
                .addOnSuccessListener(query -> {
                    for (QueryDocumentSnapshot d : query) {
                        String id = d.getString("id");
                        nomeHospitais.put(id, d.getString("nome"));
                    }
                });
    }



    private void carregarMedicos() {
        db.collection("Medico")
                .get()
                .addOnSuccessListener(query -> {
                    for (QueryDocumentSnapshot d : query) {
                        String id = d.getString("id");
                        nomeMedicos.put(id, d.getString("nome"));
                    }
                });
    }



    private void carregarPacientes() {
        db.collection("Utilizadores")
                .get()
                .addOnSuccessListener(query -> {
                    for (QueryDocumentSnapshot d : query) {
                        String id = d.getId();
                        nomePacientes.put(id, d.getString("nome"));
                    }
                });
    }




    private void carregarConsultasMedico() {
        db.collection("Consultas")
                .whereEqualTo("idMedico", idUser)
                .whereEqualTo("estado", "concluida")
                .get()
                .addOnSuccessListener(query -> {

                    consultas.clear();

                    for (QueryDocumentSnapshot d : query) {
                        Consulta c = d.toObject(Consulta.class);
                        consultas.add(c);
                    }

                    carregarExamesMedico();
                });
    }

    private void carregarExamesMedico() {
        db.collection("Exames")
                .whereEqualTo("idMedico", idUser)
                .get()
                .addOnSuccessListener(query -> {

                    exames.clear();

                    for (QueryDocumentSnapshot d : query) {
                        Exame e = d.toObject(Exame.class);
                        exames.add(e);
                    }

                    carregarMedicamentosMedico();
                });
    }

    private void carregarMedicamentosMedico() {
        db.collection("MedicamentosDosPacientes")
                .whereEqualTo("idMedico", idUser)
                .get()
                .addOnSuccessListener(query -> {

                    medicamentosDosPacientes.clear();

                    for (QueryDocumentSnapshot d : query) {
                        MedicamentosDosPacientes m = d.toObject(MedicamentosDosPacientes.class);
                        medicamentosDosPacientes.add(m);
                    }

                    recycler.setAdapter(new HistoricoMedicoAdapter(
                            consultas, exames, medicamentosDosPacientes, nomePacientes, nomeHospitais
                    ));
                });
    }


    private void carregarConsultasPaciente() {
        db.collection("Consultas")
                .whereEqualTo("idPaciente", idUser)
                .whereEqualTo("estado", "concluida")
                .get()
                .addOnSuccessListener(query -> {

                    consultas.clear();

                    for (QueryDocumentSnapshot d : query) {
                        Consulta c = d.toObject(Consulta.class);
                        consultas.add(c);
                    }

                    carregarExamesPaciente();
                });
    }

    private void carregarExamesPaciente() {
        db.collection("Exames")
                .whereEqualTo("idPaciente", idUser)
                .get()
                .addOnSuccessListener(query -> {

                    exames.clear();

                    for (QueryDocumentSnapshot d : query) {
                        Exame e = d.toObject(Exame.class);
                        exames.add(e);
                    }

                    carregarMedicamentosPaciente();
                });
    }

    private void carregarMedicamentosPaciente() {
        db.collection("Medicamentos")
                .whereEqualTo("idPaciente", idUser)
                .get()
                .addOnSuccessListener(query -> {

                    medicamentosDosPacientes.clear();

                    for (QueryDocumentSnapshot d : query) {
                        MedicamentosDosPacientes m = d.toObject(MedicamentosDosPacientes.class);
                        medicamentosDosPacientes.add(m);
                    }

                    recycler.setAdapter(new HistoricoPacienteAdapter(
                            consultas, exames, medicamentosDosPacientes, nomeMedicos, nomeHospitais
                    ));
                });
    }
}
