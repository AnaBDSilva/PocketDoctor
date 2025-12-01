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

public class HistoricoPacienteAdapter extends RecyclerView.Adapter<HistoricoPacienteAdapter.ViewHolder> {

    private List<Consulta> consultas;
    private List<Exame> exames;
    private List<Medicamento> medicamentos;
    private Map<Integer, String> nomeMedicos;
    private Map<Integer, String> nomeHospitais;

    // ---------- CONSTRUTOR CORRETO ----------
    public HistoricoPacienteAdapter(
            List<Consulta> consultas,
            List<Exame> exames,
            List<Medicamento> medicamentos,
            Map<Integer, String> nomeMedicos,
            Map<Integer, String> nomeHospitais
    ) {
        this.consultas = consultas;
        this.exames = exames;
        this.medicamentos = medicamentos;
        this.nomeMedicos = nomeMedicos;
        this.nomeHospitais = nomeHospitais;
    }

    // ----------------------------------------

    public static class ViewHolder extends RecyclerView.ViewHolder {

        LinearLayout headerLayout, expandableSection;
        TextView txtCategoria, txtMedico, txtHospital, txtData, txtExames, txtMedicamentos;
        ImageView ivExpandIcon;

        public ViewHolder(View view) {
            super(view);

            headerLayout = view.findViewById(R.id.headerLayout);
            expandableSection = view.findViewById(R.id.expandableSection);

            txtCategoria = view.findViewById(R.id.txtCategoria);
            txtMedico = view.findViewById(R.id.txtMedico);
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
                .inflate(R.layout.patient_history_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Consulta c = consultas.get(position);

        holder.txtCategoria.setText(c.getCategoria());
        holder.txtMedico.setText("Médico: " + nomeMedicos.get(c.getIdMedico()));
        holder.txtHospital.setText("Hospital: " + nomeHospitais.get(Integer.parseInt(c.getIdHospital())));
        holder.txtData.setText(c.getDataFormatada());

        // EXAMES
        StringBuilder ex = new StringBuilder();
        for (Exame e : exames) {
            if (e.getIdPaciente() == c.getIdPaciente()) {
                ex.append("- ").append(e.getTipoExame())
                        .append(" (").append(e.getData()).append(")\n");
            }
        }
        holder.txtExames.setText(ex.toString());

        // MEDICAMENTOS
        StringBuilder med = new StringBuilder();
        for (Medicamento m : medicamentos) {
            if (m.getIdPaciente() == c.getIdPaciente()) {
                med.append("- ").append(m.getNome())
                        .append(" (").append(m.getDosagem()).append(")\n");
            }
        }
        holder.txtMedicamentos.setText(med.toString());

        // EXPANDIR / RECOLHER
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
