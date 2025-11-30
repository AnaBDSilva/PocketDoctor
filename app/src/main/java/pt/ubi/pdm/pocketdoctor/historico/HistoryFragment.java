package pt.ubi.pdm.pocketdoctor.historico;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.medicamento.Medicamento;

public class HistoryFragment extends Fragment {


    private List<Consulta> listaConsultas = new ArrayList<>();
    private List<Exame> listaExames = new ArrayList<>();
    private List<Medicamento> listaMedicamentos = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_history, container, false);

        RecyclerView recycler = view.findViewById(R.id.recyclerHistorico);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        // 🔥 DADOS FICTÍCIOS SÓ PARA TESTAR O ADAPTER (SEM FIREBASE)

        // Consulta 1
        Consulta c1 = new Consulta();
        c1.setCategoria("Consulta Geral");
        c1.setIdMedico(1);
        c1.setIdPaciente(10);
        c1.setEstado("Concluída");
        c1.setData(new java.util.Date());
        ArrayList<String> notas1 = new ArrayList<>();
        notas1.add("Paciente apresenta dores de cabeça persistentes.");
        c1.setInfoAdicional(notas1);
        listaConsultas.add(c1);

        // Consulta 2
        Consulta c2 = new Consulta();
        c2.setCategoria("Cardiologia");
        c2.setIdMedico(1);
        c2.setIdPaciente(20);
        c2.setEstado("Concluída");
        c2.setData(new java.util.Date());
        ArrayList<String> notas2 = new ArrayList<>();
        notas2.add("Avaliação de rotina. Batimentos irregulares.");
        c2.setInfoAdicional(notas2);
        listaConsultas.add(c2);

        // 🔥 EXAMES
        Exame e1 = new Exame();
        e1.setIdMedico(1);
        e1.setIdPaciente(10);
        e1.setTipoExame("Análise de Sangue");
        e1.setInformacoes("Níveis altos de colesterol.");
        e1.setData(new Date());
        listaExames.add(e1);

        Exame e2 = new Exame();
        e2.setIdMedico(1);
        e2.setIdPaciente(20);
        e2.setTipoExame("ECG");
        e2.setInformacoes("Arritmia detectada.");
        e2.setData(new Date());
        listaExames.add(e2);

        // 🔥 MEDICAMENTOS
        Medicamento m1 = new Medicamento();
        m1.setIdMedico(1);
        m1.setIdPaciente(10);
        m1.setNome("Ibuprofeno");
        m1.setDosagem(400);

        listaMedicamentos.add(m1);

        Medicamento m2 = new Medicamento();
        m2.setIdMedico(1);
        m2.setIdPaciente(20);
        m2.setNome("Aspirina");
        m2.setDosagem(100);
        listaMedicamentos.add(m2);

        // ADAPTER
        HistoricoAdapter adapter = new HistoricoAdapter(listaConsultas, listaExames, listaMedicamentos);
        recycler.setAdapter(adapter);

        return view;
    }

}

