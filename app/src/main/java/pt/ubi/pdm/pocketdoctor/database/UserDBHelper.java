package pt.ubi.pdm.pocketdoctor.database;

import androidx.lifecycle.LiveData;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import pt.ubi.pdm.pocketdoctor.utilizador.Medico;
import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

//classe que vai lidar com a lógica da base de dados das classes:
// medico, paciente, utilizadores
public class UserDBHelper {
    private static UserDBHelper instance;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    private UserDBHelper() {}

    public static UserDBHelper getInstance() {
        if (instance == null) {
            instance = new UserDBHelper();
        }
        return instance;
    }

    public LiveData<Paciente> getPacient(String userId) {
        DocumentReference Paciente = db.collection("Utilizadores").document(userId);
        return new ElementByIdLiveData<>(Paciente, Paciente.class);
    }

    public LiveData<Medico> getDoctor(String userId) {
        DocumentReference Medico = db.collection("Medico").document(userId);
        return new ElementByIdLiveData<>(Medico, Medico.class);
    }

    public LiveData<List<Paciente>> getAllPacients() {
        Query allPacients = db.collection("Utilizadores");
        return new AllElementsLiveData<>(allPacients, Paciente.class);
    }

    public LiveData<List<Medico>> getAllDoctors() {
        Query allDoctors = db.collection("Medico");
        return new AllElementsLiveData<>(allDoctors, Medico.class);
    }

    public Medico getDoctorSync(String userId) {
        try {
            DocumentReference docRef = db.collection("Medico").document(userId);
            DocumentSnapshot snapshot = Tasks.await(docRef.get());

            if (snapshot != null && snapshot.exists()) {
                return snapshot.toObject(Medico.class);
            }
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }
}
