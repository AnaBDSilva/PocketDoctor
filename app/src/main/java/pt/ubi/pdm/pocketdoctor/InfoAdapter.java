package pt.ubi.pdm.pocketdoctor;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.hospital.Hospital;

public class InfoAdapter extends RecyclerView.Adapter<InfoAdapter.InfoViewHolder> {

    private List<Hospital> hospitais;
    private int expandedPosition = -1;
    private int previousExpandedPosition = -1;

    public InfoAdapter(List<Hospital> lista) {
        this.hospitais = lista;
    }

    public void updateList(List<Hospital> novaLista) {
        this.hospitais = novaLista;
        expandedPosition = -1;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public InfoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hospital_info, parent, false);
        return new InfoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InfoViewHolder holder, int position) {

        Hospital hospital = hospitais.get(position);
        int corTelefone = Color.parseColor("#7997A1");

        holder.tvNome.setText(hospital.getNome());
        holder.tvMorada.setText(hospital.getMorada());
        holder.tvTelefone.setText("Telefone: " + hospital.getTelefone());
        holder.tvTelefone.setTextColor(corTelefone);
        holder.tvCodigoPostal.setText(hospital.getCodigo_postal());

        // NOVAS INFORMAÇÕES ESTÁTICAS (não dependem do modelo)
        //holder.tvMarcarAte.setText("Pode marcar consulta até 2 dias antes");
        //holder.tvRemarcarAte.setText("Pode remarcar até 24h antes");
        //holder.tvEditarAte.setText("Pode editar dados até 12h antes");

        boolean isExpanded = position == expandedPosition;
        holder.expandLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

        if (isExpanded)
            previousExpandedPosition = position;

        holder.itemView.setOnClickListener(v -> {
            boolean currentlyExpanded = position == expandedPosition;
            expandedPosition = currentlyExpanded ? -1 : position;
            notifyItemChanged(previousExpandedPosition);
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return hospitais.size();
    }

    public static class InfoViewHolder extends RecyclerView.ViewHolder {

        TextView tvNome, tvMorada, tvTelefone, tvCodigoPostal;
        TextView tvCancelamento, tvRemarcacao, tvMarcarAte, tvRemarcarAte, tvEditarAte;
        LinearLayout expandLayout;

        public InfoViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNome = itemView.findViewById(R.id.nameHospital);
            tvMorada = itemView.findViewById(R.id.hospitalMorada2);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
            tvCodigoPostal = itemView.findViewById(R.id.tvcodigoPostal);

            // CAMPOS JÁ EXISTENTES
            tvCancelamento = itemView.findViewById(R.id.tvCancelamento);
            //tvRemarcacao = itemView.findViewById(R.id.tvRemarcacao);

            // NOVOS CAMPOS ESTÁTICOS
            tvMarcarAte = itemView.findViewById(R.id.tvMarcarAte);
           // tvRemarcarAte = itemView.findViewById(R.id.tvRemarcarAte);
            tvEditarAte = itemView.findViewById(R.id.tvEditarAte);

            expandLayout = itemView.findViewById(R.id.expandLayout);
        }
    }
}
