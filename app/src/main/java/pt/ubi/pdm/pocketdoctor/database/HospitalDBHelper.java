package pt.ubi.pdm.pocketdoctor.database;

import android.content.Context;
import android.widget.Toast;

import androidx.lifecycle.LiveData;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.exame.ExamesDisponiveis;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.medicamento.MedicamentosDosPacientes;

//classe que vai lidar com a lógica da base de dados das classes:
// hospital, exames
public class HospitalDBHelper {
    private static HospitalDBHelper instance;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    private HospitalDBHelper() {
    }

    public static HospitalDBHelper getInstance() {
        if (instance == null) {
            instance = new HospitalDBHelper();
        }
        return instance;
    }


    //HOSPITAIS
    public LiveData<Hospital> getUserHospital(String hospitalId) {
        DocumentReference allUserHospitals = db.collection("Hospital").document(hospitalId);
        return new ElementByIdLiveData<>(allUserHospitals, Hospital.class);
    }

    public LiveData<List<Hospital>> getAllHospitals() {
        Query allHospitals = db.collection("Hospital");
        return new AllElementsLiveData<>(allHospitals, Hospital.class);
    }

    public Hospital getHospitalByIdSync(String hospitalId) {
        try {
            DocumentReference docRef = db.collection("Hospital").document(hospitalId);
            DocumentSnapshot snapshot = Tasks.await(docRef.get());

            if (snapshot != null && snapshot.exists()) {
                return snapshot.toObject(Hospital.class);
            }
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    //EXAMES
    public LiveData<List<Exame>> getAllUserExams(String userId) {
        Query allUserExams = db.collection("Exames").whereEqualTo("idPaciente", userId);
        return new AllElementsLiveData<>(allUserExams, Exame.class);
    }

    public LiveData<List<Exame>> getAllExams(String idConsulta) {
        Query allExams = db.collection("Exames").whereEqualTo("idConsulta", idConsulta);
        return new AllElementsLiveData<>(allExams, Exame.class);
    }

    public void adicionarExame(Exame exam1, Context context) {
        db.collection("Exames")
                .add(exam1)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(context, "Exame adicionado!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(context, "Erro ao adicionar exame.", Toast.LENGTH_SHORT).show();
                });
    }

    public LiveData<List<ExamesDisponiveis>> getAllExamsAvailable() {
        Query allExams = db.collection("ExamesDisponiveis");
        return new AllElementsLiveData<>(allExams, ExamesDisponiveis.class);
    }

    public void atualizarEstadoExame(String exameId, String estado, Context context) {
        DocumentReference documentoRef = db.collection("Exames").document(exameId);
        Map<String, Object> updates = new HashMap<>();
        updates.put("estado", estado);
        documentoRef.update(updates)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(context, "Exame concluído!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(context, "Erro ao concluir.", Toast.LENGTH_SHORT).show();
                });
    }


}
