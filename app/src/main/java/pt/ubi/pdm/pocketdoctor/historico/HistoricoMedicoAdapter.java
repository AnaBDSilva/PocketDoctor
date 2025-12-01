package pt.ubi.pdm.pocketdoctor.historico;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.medicamento.Medicamento;

public class HistoricoMedicoAdapter extends RecyclerView.Adapter<HistoricoMedicoAdapter.ViewHolder> {

    private List<Consulta> consultas;
    private List<Exame> exames;
    private List<Medicamento> medicamentos;
    private Map<Integer, String> nomePacientes;
    private Map<Integer, String> nomeHospitais;

    public HistoricoMedicoAdapter(
            List<Consulta> consultas,
            List<Exame> exames,
            List<Medicamento> medicamentos,
            Map<Integer, String> nomePacientes,
            Map<Integer, String> nomeHospitais
    ) {
        this.consultas = consultas;
        this.exames = exames;
        this.medicamentos = medicamentos;
        this.nomePacientes = nomePacientes;
        this.nomeHospitais = nomeHospitais;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        LinearLayout headerLayout, expandableSection;
        TextView txtCategoria, txtPaciente, txtHospital, txtData, txtExames, txtMedicamentos;
        ImageView ivExpandIcon;

        public ViewHolder(View view) {
            super(view);

            headerLayout = view.findViewById(R.id.headerLayout);
            expandableSection = view.findViewById(R.id.expandableSection);

            txtCategoria = view.findViewById(R.id.txtCategoria);
            txtPaciente = view.findViewById(R.id.txtPaciente);
            txtHospital = view.findViewById(R.id.txtHospital);
            txtData = view.findViewById(R.id.txtData);
            txtExames = view.findViewById(R.id.txtExames);
            txtMedicamentos = view.findViewById(R.id.txtMedicamentos);

            ivExpandIcon = view.findViewById(R.id.ivExpandIcon);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historico_medico, parent, false);

        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Consulta c = consultas.get(position);

        // ---- CABEÇALHO ----
        holder.txtCategoria.setText(c.getCategoria());
        holder.txtPaciente.setText("Paciente: " + nomePacientes.getOrDefault(c.getIdPaciente(), "Desconhecido"));
        holder.txtHospital.setText("Hospital: " + nomeHospitais.getOrDefault(Integer.parseInt(c.getIdHospital()), "Desconhecido"));
        holder.txtData.setText(c.getDataFormatada());

        // ---- EXAMES DO PACIENTE COM ESTE MÉDICO ----
        StringBuilder examesTxt = new StringBuilder();
        int countExames = 0;

        for (Exame e : exames) {

            boolean mesmoPaciente = e.getIdPaciente() == c.getIdPaciente();
            int idMedicoConsulta = Integer.parseInt(c.getIdMedico());
            boolean mesmoMedico = e.getIdMedico() == idMedicoConsulta;


            if (mesmoPaciente && mesmoMedico) {

                countExames++;

                examesTxt.append("• ")
                        .append(e.getTipoExame())
                        .append(" — ")
                        .append(e.getData() != null ? e.getData().toString() : "Data indisponível")
                        .append("\n");
            }
        }

        if (countExames == 0)
            holder.txtExames.setText("Nenhum exame prescrito nesta consulta.");
        else
            holder.txtExames.setText(examesTxt.toString());


        // ---- MEDICAMENTOS DO PACIENTE COM ESTE MÉDICO ----
        StringBuilder medsTxt = new StringBuilder();
        int countMedicamentos = 0;

        for (Medicamento m : medicamentos) {

            boolean mesmoPaciente = m.getIdPaciente() == c.getIdPaciente(); // int
            int idMedicoConsulta = Integer.parseInt(c.getIdMedico());
            boolean mesmoMedico = m.getIdMedico() == idMedicoConsulta;
            // String

            if (mesmoPaciente && mesmoMedico) {

                countMedicamentos++;

                medsTxt.append("• ")
                        .append(m.getNome())
                        .append(" — ")
                        .append(m.getDosagem()).append(" mg\n");
            }
        }

        if (countMedicamentos == 0)
            holder.txtMedicamentos.setText("Nenhum medicamento prescrito.");
        else
            holder.txtMedicamentos.setText(medsTxt.toString());


        // ---- ANIMAÇÃO DO EXPAND ----
        holder.headerLayout.setOnClickListener(v -> {
            if (holder.expandableSection.getVisibility() == View.GONE) {
                holder.expandableSection.setVisibility(View.VISIBLE);
                holder.ivExpandIcon.animate().rotation(180).setDuration(200).start();
            } else {
                holder.expandableSection.setVisibility(View.GONE);
                holder.ivExpandIcon.animate().rotation(0).setDuration(200).start();
            }
        });
    }

    @Override
    public int getItemCount() {
        return consultas.size();
    }
}
