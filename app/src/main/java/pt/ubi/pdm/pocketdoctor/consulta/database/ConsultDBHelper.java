package pt.ubi.pdm.pocketdoctor.consulta.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;
import pt.ubi.pdm.pocketdoctor.utilizador.database.AllUserLiveData;
import pt.ubi.pdm.pocketdoctor.utilizador.database.UserLiveData;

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
/*
    public LiveData<Paciente> getUserConsult(String userId) {
        DocumentReference Consulta = db.collection("Consultas").document(userId);
        return new UserLiveData(Consulta);
    }*/

    public LiveData<ArrayList<Consulta>> getAllUserConsults(String userId) {
        Query allPacients = db.collection("Consultas").whereEqualTo("idPaciente", userId);
        return new AllUserConsultsLiveData(allPacients);
    }
}
