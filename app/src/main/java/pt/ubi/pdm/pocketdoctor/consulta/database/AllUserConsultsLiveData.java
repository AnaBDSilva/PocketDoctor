package pt.ubi.pdm.pocketdoctor.consulta.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.utilizador.Paciente;

public class AllUserConsultsLiveData extends LiveData<ArrayList<Consulta>> {
    private ListenerRegistration registration;
    private final Query query;

    public AllUserConsultsLiveData(Query query) {
        this.query = query;
    }

    @Override
    protected void onActive() {
        registration = query.addSnapshotListener((querySnapshot, e) -> {
            if (e != null) {
                return;
            }

            if (querySnapshot != null) {
                ArrayList<Consulta> consultaList = new ArrayList<>();

                for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                    try {
                        Consulta p = document.toObject(Consulta.class);
                        consultaList.add(p);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

                setValue(consultaList);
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