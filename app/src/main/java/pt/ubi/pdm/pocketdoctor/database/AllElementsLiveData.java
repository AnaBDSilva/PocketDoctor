package pt.ubi.pdm.pocketdoctor.database;

import androidx.lifecycle.LiveData;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class AllElementsLiveData<T> extends LiveData<List<T>> {
    private ListenerRegistration registration;
    private final Query query;
    private final Class<T> type;

    public AllElementsLiveData(Query query, Class<T> type) {
        this.query = query;
        this.type = type;
    }

    @Override
    protected void onActive() {
        registration = query.addSnapshotListener((querySnapshot, e) -> {
            if (e != null) {
                return;
            }

            if (querySnapshot != null) {
                List<T> itemList = new ArrayList<>();

                for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                    try {
                        T item = document.toObject(type);
                        itemList.add(item);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

                setValue(itemList);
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