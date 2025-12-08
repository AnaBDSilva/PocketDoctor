package pt.ubi.pdm.pocketdoctor.database;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.classes.ConsultaDetalhada;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;
import pt.ubi.pdm.pocketdoctor.utilizador.classes.Medico;

public class AllUserConsultsDetailed extends ViewModel {
    private final LiveData<List<Consulta>> consultasSource;
    private final MediatorLiveData<List<ConsultaDetalhada>> consultasDetalhadas = new MediatorLiveData<>();
    private final ConsultDBHelper consultaDB = ConsultDBHelper.getInstance();
    private final HospitalDBHelper hospitalDB = HospitalDBHelper.getInstance();
    private final ConsultDBHelper consultDB = ConsultDBHelper.getInstance();
    private final UserDBHelper medicoDB = UserDBHelper.getInstance();
    private final FirebaseAuth auth = FirebaseAuth.getInstance();
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();


    public AllUserConsultsDetailed() {
        consultasSource = consultDB.getAllUserConsults(auth.getCurrentUser().getUid(),"marcada");
        consultasDetalhadas.addSource(consultasSource, this::processarListaConsultas);
    }

    public LiveData<List<ConsultaDetalhada>> getConsultasDetalhadas() {
        return consultasDetalhadas;
    }

    private void processarListaConsultas(List<Consulta> listaConsultas) {
        if (listaConsultas == null || listaConsultas.isEmpty()) {
            consultasDetalhadas.setValue(new ArrayList<>());
            return;
        }

        executorService.execute(() -> {
            List<ConsultaDetalhada> consultasRV = new ArrayList<>();

            for (Consulta consulta : listaConsultas) {
                Hospital hospital = hospitalDB.getHospitalByIdSync(consulta.getIdHospital());
                Medico medico = medicoDB.getDoctorSync(consulta.getIdMedico());
                String nomeMedico = "";
                String nomeHospital = "";

                if(medico != null)
                    nomeMedico = medico.getNome();

                if(hospital != null)
                    nomeHospital = hospital.getNome();

                consultasRV.add(new ConsultaDetalhada(
                        consulta.getId(),
                        consulta.getCategoria(),
                        nomeHospital,
                        nomeMedico,
                        consulta.getDataSozinhaFormatada(),
                        consulta.getHoraFormatada(),
                        ""
                ));
            }
            consultasDetalhadas.postValue(consultasRV);
        });

    }
    @Override
    protected void onCleared() {
        super.onCleared();
        executorService.shutdown();
    }
}
