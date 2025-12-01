package pt.ubi.pdm.pocketdoctor.utilizador.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query; // Use Query, not DocumentReference
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

public class AllUserLiveData extends LiveData<ArrayList<Paciente>> {
    private ListenerRegistration registration;
    private final Query query;

    public AllUserLiveData(Query query) {
        this.query = query;
    }

    @Override
    protected void onActive() {
        registration = query.addSnapshotListener((querySnapshot, e) -> {
            if (e != null) {
                return;
            }

            if (querySnapshot != null) {
                ArrayList<Paciente> pacienteList = new ArrayList<>();

                for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                    try {
                        Paciente p = document.toObject(Paciente.class);
                        pacienteList.add(p);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

                setValue(pacienteList);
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