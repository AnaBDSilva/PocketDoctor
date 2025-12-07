package pt.ubi.pdm.pocketdoctor.database;

import android.content.Context;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.medicamento.Medicamentos;
import pt.ubi.pdm.pocketdoctor.medicamento.MedicamentosDosPacientes;

//classe que vai lidar com a lógica da base de dados das classes:
// consulta, medicamento
public class ConsultDBHelper {
    private static ConsultDBHelper instance;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    private ConsultDBHelper() {}

    public static ConsultDBHelper getInstance() {
        if (instance == null) {
            instance = new ConsultDBHelper();
        }
        return instance;
    }

    //CONSULTAS
    public LiveData<Consulta> getConsult(String consultId) {
        DocumentReference consult = db.collection("Consultas").document(consultId);
        return new ElementByIdLiveData<>(consult, Consulta.class);
    }

    public LiveData<List<Consulta>> getAllUserConsults(String userId, String estado) {
        Query allConsults = db.collection("Consultas").whereEqualTo("idPaciente", userId).whereEqualTo("estado",estado);
        return new AllElementsLiveData<>(allConsults, Consulta.class);
    }

    public LiveData<List<MedicamentosDosPacientes>> getAllMedicine(String consultaId) {
        Query allMeds = db.collection("MedicamentosPacientes").whereEqualTo("idConsulta", consultaId);
        return new AllElementsLiveData<>(allMeds, MedicamentosDosPacientes.class);
    }

    public LiveData<List<Consulta>> getAllConsults() {
        Query allConsults = db.collection("Consultas");
        return new AllElementsLiveData<>(allConsults, Consulta.class);
    }

    //save data
    public void atualizarInfoAdicionalConsulta(String consultaId, String novoConteudo) {
        DocumentReference documentoRef = db.collection("Consultas").document(consultaId);
        Map<String, Object> updates = new HashMap<>();
        updates.put("infoAdicional", novoConteudo);
        documentoRef.update(updates);
    }

    public void atualizarConsulta(String consultaId, String categoria, String hora, Date data, String info) {
        DocumentReference documentoRef = db.collection("Consultas").document(consultaId);
        Map<String, Object> updates = new HashMap<>();
        updates.put("categoria", categoria);
        updates.put("data", data);
        updates.put("hora", hora);
        updates.put("infoAdicional", info);
        documentoRef.update(updates);
    }

    public void atualizarEstadoConsulta(String consultaId, String estado) {
        DocumentReference documentoRef = db.collection("Consultas").document(consultaId);
        Map<String, Object> updates = new HashMap<>();
        updates.put("estado", estado);
        documentoRef.update(updates);
    }

    public void atualizarComentario(String consultaId, String coment) {
        DocumentReference documentoRef = db.collection("Consultas").document(consultaId);
        Map<String, Object> updates = new HashMap<>();
        updates.put("comentarioMedico", coment);
        documentoRef.update(updates);
    }

    public void cancelarConsulta(String idConsulta, Context context){
        db.collection("Consultas").document(idConsulta)
                .delete()
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Toast.makeText(context, "Consulta cancelada com sucesso!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(context, "Erro ao cancelar consulta.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    //MEDICAMENTOS
    public void adicionarMedicamento(MedicamentosDosPacientes med1, Context context) {
        db.collection("MedicamentosDosPacientes")
                .add(med1)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(context, "Medicamentos adicionado!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(context, "Erro ao adicionar medicamentos.", Toast.LENGTH_SHORT).show();
                });
    }

    public LiveData<List<Medicamentos>> getAllMeds() {
        Query allMeds = db.collection("Medicamentos");
        return new AllElementsLiveData<>(allMeds, Medicamentos.class);
    }

}
