package pt.ubi.pdm.pocketdoctor.hospital;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;
import java.util.Locale;

import pt.ubi.pdm.pocketdoctor.R;

public class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder> {

    public interface OnHospitalClick {
        void onClick(Hospital hospital);
    }

    private List<Hospital> hospitais;
    private OnHospitalClick listener;
    private boolean mostrarDistancia = true;



    private int hospitalSelecionado = RecyclerView.NO_POSITION;

    public HospitalAdapter(List<Hospital> lista, OnHospitalClick listener) {
        this.hospitais = lista;
        this.listener = listener;
    }



    public void setMostrarDistancia(boolean mostrarDistancia) {
        this.mostrarDistancia = mostrarDistancia;
        notifyDataSetChanged();
    }

    public void limparSelecao() {
        int antigoHosp = hospitalSelecionado;
        hospitalSelecionado = RecyclerView.NO_POSITION;
        if (antigoHosp != RecyclerView.NO_POSITION){
            notifyItemChanged(antigoHosp);
        }
    }

    public void updateList(List<Hospital> novaLista) {
        this.hospitais = novaLista;
        hospitalSelecionado = RecyclerView.NO_POSITION;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HospitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hospital, parent, false);
        return new HospitalViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HospitalViewHolder holder, int position) {
        Hospital hospital = hospitais.get(position);
        int corDistancia= Color.parseColor("#7997A1");

        holder.hospitalNome.setText(hospital.getNome());
        holder.hospitalMorada.setText(hospital.getMorada());

        if (mostrarDistancia) {
            String dist = String.format(Locale.getDefault(), "%.1f km", hospital.getDistanciaKm());
            holder.hospitalDistancia.setText(dist);
            holder.hospitalDistancia.setVisibility(View.VISIBLE);
            holder.hospitalDistancia.setTextColor(corDistancia);
        } else {
            holder.hospitalDistancia.setVisibility(View.GONE);
        }



        int selecionado = Color.parseColor("#F0F8FF");
        int notSelecionado = Color.parseColor("#FFFFFFFF");
        int corTexto = Color.parseColor("#191970");

        if (position == hospitalSelecionado) {
            holder.cardViewHospitais.setCardBackgroundColor(selecionado);
        } else {
            holder.cardViewHospitais.setCardBackgroundColor(notSelecionado);
        }

        holder.hospitalNome.setTextColor(corTexto);
        holder.hospitalMorada.setTextColor(corTexto);
        holder.hospitalDistancia.setTextColor(corDistancia);


        holder.cardViewHospitais.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            int oldPosition = hospitalSelecionado;
            hospitalSelecionado = pos;

            if (oldPosition != RecyclerView.NO_POSITION) notifyItemChanged(oldPosition);
            notifyItemChanged(pos);

            if (listener != null) listener.onClick(hospital);
        });
    }

    @Override
    public int getItemCount() {
        return hospitais != null ? hospitais.size() : 0;
    }

    static class HospitalViewHolder extends RecyclerView.ViewHolder {
        TextView hospitalNome, hospitalMorada, hospitalDistancia;
        MaterialCardView cardViewHospitais;

        public HospitalViewHolder(@NonNull View itemView) {
            super(itemView);
            hospitalNome = itemView.findViewById(R.id.hospitalNome);
            hospitalMorada = itemView.findViewById(R.id.hospitalMorada);
            hospitalDistancia = itemView.findViewById(R.id.hospitalDistancia);
            cardViewHospitais = itemView.findViewById(R.id.cardViewHospitais);
        }
    }
}
