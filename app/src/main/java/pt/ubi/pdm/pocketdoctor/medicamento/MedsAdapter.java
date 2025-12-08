package pt.ubi.pdm.pocketdoctor.medicamento;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import pt.ubi.pdm.pocketdoctor.R;

public class MedsAdapter extends RecyclerView.Adapter<MedsAdapter.ViewHolder> {
    Context context;
    private List<MedicamentosDosPacientes> meds = new ArrayList<>();

    public MedsAdapter(Context context, List<MedicamentosDosPacientes> meds) {
        this.context = context;
        this.meds = meds;
    }

    public void setMeds(ArrayList<MedicamentosDosPacientes> novasConsultas) {
        this.meds = novasConsultas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MedsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_meds, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedsAdapter.ViewHolder holder, int position) {
        MedicamentosDosPacientes med = meds.get(position);

        holder.TVnomeMedicamento.setText(med.getNome());
        holder.TVdosagem.setText(med.getDosagem());

        if (med.getInstrucoes() != null && !med.getInstrucoes().isEmpty()) {
            holder.TVinstrucoes.setText(med.getInstrucoes());
        } else {
            holder.TVinstrucoes.setText("Sem instruções adicionais.");
        }

        if (med.getDataLimite() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            String dataFormatada = sdf.format(med.getDataLimite());

            holder.TVdataLimite.setText("Válido até: " + dataFormatada);
            holder.TVdataLimite.setVisibility(View.VISIBLE);
        } else {
            holder.TVdataLimite.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return meds.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVnomeMedicamento, TVdosagem, TVinstrucoes, TVdataLimite;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVnomeMedicamento = itemView.findViewById(R.id.TVnomeMedicamento);
            TVdosagem = itemView.findViewById(R.id.TVdosagem);
            TVinstrucoes = itemView.findViewById(R.id.TVinstrucoes);
            TVdataLimite = itemView.findViewById(R.id.TVdataLimite);
        }
    }
}