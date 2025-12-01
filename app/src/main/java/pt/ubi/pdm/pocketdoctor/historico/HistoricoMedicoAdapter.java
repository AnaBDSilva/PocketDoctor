package pt.ubi.pdm.pocketdoctor.historico;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.exame.Exame;
import pt.ubi.pdm.pocketdoctor.medicamento.Medicamento;

public class HistoricoMedicoAdapter extends RecyclerView.Adapter<HistoricoMedicoAdapter.HistoricoViewHolder> {

    private List<Consulta> consultas;
    private List<Exame> exames;
    private List<Medicamento> medicamentos;

    public HistoricoMedicoAdapter(List<Consulta> consultas,
                                  List<Exame> exames,
                                  List<Medicamento> medicamentos) {
        this.consultas = consultas;
        this.exames = exames;
        this.medicamentos = medicamentos;
    }

    @NonNull
    @Override
    public HistoricoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historico, parent, false);
        return new HistoricoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoricoViewHolder holder, int position) {

        Consulta consulta = consultas.get(position);

        holder.tvCategoria.setText(consulta.getCategoria());
        holder.tvData.setText(consulta.getDataFormatada());

        // Info adicional
        if (!consulta.getInfoAdicional().isEmpty())
            holder.tvDescricao.setText(consulta.getInfoAdicional().get(0));
        else
            holder.tvDescricao.setText("Sem notas adicionais.");

        // EXAMES
        holder.containerExames.removeAllViews();
        for (Exame e : exames) {
            if (e.getIdPaciente() == consulta.getIdPaciente() &&
                    e.getIdMedico() == consulta.getIdMedico()) {

                TextView t = new TextView(holder.itemView.getContext());
                t.setText("- " + e.getTipoExame() + " (" + e.getData().toString() + ")");
                holder.containerExames.addView(t);
            }
        }

        // MEDICAMENTOS
        holder.containerMedicamentos.removeAllViews();
        for (Medicamento m : medicamentos) {
            if (m.getIdPaciente() == consulta.getIdPaciente() &&
                    m.getIdMedico() == consulta.getIdMedico()) {

                TextView t = new TextView(holder.itemView.getContext());
                t.setText("- " + m.getNome() + " (" + m.getDosagem() + ")");
                holder.containerMedicamentos.addView(t);
            }
        }

        // EXPAND/COLLAPSE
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

    public static class HistoricoViewHolder extends RecyclerView.ViewHolder {

        TextView tvCategoria, tvData, tvDescricao;
        LinearLayout headerLayout, expandableSection, containerExames, containerMedicamentos;
        ImageView ivExpandIcon;

        public HistoricoViewHolder(@NonNull View itemView) {
            super(itemView);

            headerLayout = itemView.findViewById(R.id.headerLayout);
            ivExpandIcon = itemView.findViewById(R.id.ivExpandIcon);

            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvData = itemView.findViewById(R.id.tvData);
            tvDescricao = itemView.findViewById(R.id.tvDescricao);

            expandableSection = itemView.findViewById(R.id.expandableSection);
            containerExames = itemView.findViewById(R.id.containerExames);
            containerMedicamentos = itemView.findViewById(R.id.containerMedicamentos);
        }
    }
}
