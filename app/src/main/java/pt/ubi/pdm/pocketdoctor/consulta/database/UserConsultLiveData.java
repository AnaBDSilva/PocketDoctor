package pt.ubi.pdm.pocketdoctor.consulta.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;

import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

public class UserConsultLiveData extends LiveData<Paciente> {
    private ListenerRegistration registration;
    private final Query documentRef;

    public UserConsultLiveData(Query docRef) {
        this.documentRef = docRef;
    }
    @Override
    protected void onActive() {
        registration = documentRef.addSnapshotListener((snapshot, e) -> {
            if (e != null) {
                return;
            }
            if (snapshot != null) {
                try {
                    //Paciente user = snapshot.toObject(Paciente.class);
                    //setValue(user);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
    @Override
    protected void onInactive() {
        if (registration != null) {
            registration.remove();
            registration = null;
        }
    }
}
