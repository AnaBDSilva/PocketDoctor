package pt.ubi.pdm.pocketdoctor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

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


        if (hospital.isPrivado()) {
            holder.iconPrivado.setBackgroundResource(R.drawable.green_circle_bg);
            holder.iconPrivado.setImageResource(R.drawable.ic_check);
            holder.tvPrivado.setText("Privado");
        } else {
            holder.iconPrivado.setBackgroundResource(R.drawable.red_circle_bg);
            holder.iconPrivado.setImageResource(R.drawable.ic_close);
            holder.tvPrivado.setText("Público");
        }


        if (hospital.isUrgencias()) {
            holder.iconUrgencias.setBackgroundResource(R.drawable.green_circle_bg);
            holder.iconUrgencias.setImageResource(R.drawable.ic_check);
            holder.tvUrgencias.setText("Urgências");
        } else {
            holder.iconUrgencias.setBackgroundResource(R.drawable.red_circle_bg);
            holder.iconUrgencias.setImageResource(R.drawable.ic_close);
            holder.tvUrgencias.setText("Sem urgências");
        }

        boolean isExpanded = position == expandedPosition;
        holder.expandLayout.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

        if (isExpanded) {
            previousExpandedPosition = position;
        }

        holder.itemView.setOnClickListener(v -> {
            boolean currentlyExpanded = (position == expandedPosition);
            expandedPosition = currentlyExpanded ? -1 : position;

            notifyItemChanged(previousExpandedPosition);
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return hospitais != null ? hospitais.size() : 0;
    }

    public static class InfoViewHolder extends RecyclerView.ViewHolder {

        TextView tvNome, tvMorada, tvTelefone, tvCodigoPostal;
        TextView tvPrivado, tvUrgencias;
        ImageView iconPrivado, iconUrgencias;
        LinearLayout expandLayout;

        public InfoViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNome = itemView.findViewById(R.id.nameHospital);
            tvMorada = itemView.findViewById(R.id.hospitalMorada2);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
            tvCodigoPostal = itemView.findViewById(R.id.tvcodigoPostal);

            tvPrivado = itemView.findViewById(R.id.tvPrivado);
            tvUrgencias = itemView.findViewById(R.id.tvUrgencias);

            iconPrivado = itemView.findViewById(R.id.iconPrivado);
            iconUrgencias = itemView.findViewById(R.id.iconUrgencias);

            expandLayout = itemView.findViewById(R.id.expandLayout);
        }
    }
}
