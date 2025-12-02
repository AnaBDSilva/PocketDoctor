package pt.ubi.pdm.pocketdoctor.utilizador.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.ListenerRegistration;

import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

public class UserLiveData extends LiveData<Paciente> {
    private ListenerRegistration registration;
    private final DocumentReference documentRef;

    public UserLiveData(DocumentReference docRef) {
        this.documentRef = docRef;
    }
    @Override
    protected void onActive() {
        registration = documentRef.addSnapshotListener((snapshot, e) -> {
            if (e != null) {
                return;
            }
            if (snapshot != null && snapshot.exists()) {
                try {
                    Paciente user = snapshot.toObject(Paciente.class);
                    setValue(user);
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
