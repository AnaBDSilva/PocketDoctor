package pt.ubi.pdm.pocketdoctor.database;

import androidx.lifecycle.LiveData;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.List;
import java.util.concurrent.ExecutionException;

import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.medicamento.Medicamento;

//classe que vai lidar com a lógica da base de dados das classes:
// hospital, consulta, medicamento e exames
public class HospitalDBHelper {
    private static HospitalDBHelper instance;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    private HospitalDBHelper() {}

    public static HospitalDBHelper getInstance() {
        if (instance == null) {
            instance = new HospitalDBHelper();
        }
        return instance;
    }

    public LiveData<List<Consulta>> getAllUserConsults(String userId) {
        Query allConsults = db.collection("Consultas").whereEqualTo("idPaciente", userId);
        return new AllElementsLiveData<>(allConsults, Consulta.class);
    }

    public LiveData<List<Consulta>> getAllConsults(String userId) {
        Query allConsults = db.collection("Consultas");
        return new AllElementsLiveData<>(allConsults, Consulta.class);
    }

    public LiveData<Hospital> getUserHospital(String hospitalId) {
        DocumentReference allUserHospitals = db.collection("Hospitais").document(hospitalId);
        return new ElementByIdLiveData<>(allUserHospitals, Hospital.class);
    }

    public LiveData<List<Hospital>> getAllHospitals() {
        Query allHospitals = db.collection("Hospitais");
        return new AllElementsLiveData<>(allHospitals, Hospital.class);
    }

    public LiveData<List<Medicamento>> getAllMedicaments() {
        Query allMedicaments = db.collection("Medicamentos");
        return new AllElementsLiveData<>(allMedicaments, Medicamento.class);
    }

    public LiveData<List<Exame>> getAllUserExams(String userId) {
        Query allUserExams = db.collection("Exames").whereEqualTo("idPaciente", userId);
        return new AllElementsLiveData<>(allUserExams, Exame.class);
    }

    public LiveData<List<Exame>> getAllExams() {
        Query allExams = db.collection("Exames");
        return new AllElementsLiveData<>(allExams, Exame.class);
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
}
