package pt.ubi.pdm.pocketdoctor.utilizador.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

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
        return new UserLiveData(Paciente);
    }

    public LiveData<ArrayList<Paciente>> getAllPacients() {
        Query allPacients = db.collection("Utilizadores");
        return new AllUserLiveData(allPacients);
    }
}
