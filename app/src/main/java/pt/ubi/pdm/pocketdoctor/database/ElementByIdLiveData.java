package pt.ubi.pdm.pocketdoctor.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.ListenerRegistration;

public class ElementByIdLiveData<T> extends LiveData<T> {
    private ListenerRegistration registration;
    private final DocumentReference documentRef;
    private final Class<T> type;

    public ElementByIdLiveData(DocumentReference docRef, Class<T> type) {
        this.documentRef = docRef;
        this.type = type;
    }
    @Override
    protected void onActive() {
        registration = documentRef.addSnapshotListener((snapshot, e) -> {
            if (e != null) {
                return;
            }
            if (snapshot != null && snapshot.exists()) {
                try {
                    T user = snapshot.toObject(type);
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
