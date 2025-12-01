package pt.ubi.pdm.pocketdoctor.historico;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.medicamento.Medicamento;

public class HistoryFragment extends Fragment {

    private RecyclerView recycler;
    private FirebaseFirestore db;

    private String tipoUser;
    private long idUser;

    private List<Consulta> consultas = new ArrayList<>();
    private List<Exame> exames = new ArrayList<>();
    private List<Medicamento> medicamentos = new ArrayList<>();

    private Map<Integer, String> nomeMedicos = new HashMap<>();
    private Map<Integer, String> nomeHospitais = new HashMap<>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_history, container, false);
        recycler = view.findViewById(R.id.recyclerHistorico);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        db = FirebaseFirestore.getInstance();

        SharedPreferences prefs = getActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE);
        tipoUser = prefs.getString("tipo", "PACIENTE");
        idUser = prefs.getLong("idUser", -1);

        if (idUser == -1) {
            Toast.makeText(getContext(), "Erro: utilizador não encontrado", Toast.LENGTH_SHORT).show();
            return view;
        }

        carregarHospitais();
        carregarMedicos();

        if (tipoUser.equals("MEDICO")) {
            carregarConsultasMedico();
        } else {
            carregarConsultasPaciente();
        }

        return view;
    }

    private void carregarHospitais() {
        db.collection("Hospitais")
                .get()
                .addOnSuccessListener(query -> {
                    for (QueryDocumentSnapshot d : query) {
                        int id = d.getLong("id").intValue();
                        nomeHospitais.put(id, d.getString("nome"));
                    }
                });
    }

    private void carregarMedicos() {
        db.collection("Medico")
                .get()
                .addOnSuccessListener(query -> {
                    for (QueryDocumentSnapshot d : query) {
                        int id = d.getLong("id").intValue();
                        nomeMedicos.put(id, d.getString("nome"));
                    }
                });
    }


    private void carregarConsultasMedico() {
        db.collection("Consultas")
                .whereEqualTo("idMedico", (int) idUser)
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
                .whereEqualTo("idMedico", (int) idUser)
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
        db.collection("Medicamentos")
                .whereEqualTo("idMedico", (int) idUser)
                .get()
                .addOnSuccessListener(query -> {

                    medicamentos.clear();

                    for (QueryDocumentSnapshot d : query) {
                        Medicamento m = d.toObject(Medicamento.class);
                        medicamentos.add(m);
                    }

                    recycler.setAdapter(new HistoricoMedicoAdapter(
                            consultas, exames, medicamentos
                    ));
                });
    }

    private void carregarConsultasPaciente() {
        db.collection("Consultas")
                .whereEqualTo("idPaciente", (int) idUser)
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
                .whereEqualTo("idPaciente", (int) idUser)
                .get()
                .addOnSuccessListener(q -> {

                    exames.clear();

                    for (QueryDocumentSnapshot d : q) {
                        Exame e = d.toObject(Exame.class);
                        exames.add(e);
                    }

                    carregarMedicamentosPaciente();
                });
    }

    private void carregarMedicamentosPaciente() {
        db.collection("Medicamentos")
                .whereEqualTo("idPaciente", (int) idUser)
                .get()
                .addOnSuccessListener(q -> {

                    medicamentos.clear();

                    for (QueryDocumentSnapshot d : q) {
                        Medicamento m = d.toObject(Medicamento.class);
                        medicamentos.add(m);
                    }

                    recycler.setAdapter(new HistoricoPacienteAdapter(
                            consultas, exames, medicamentos, nomeMedicos, nomeHospitais
                    ));
                });
    }
}
