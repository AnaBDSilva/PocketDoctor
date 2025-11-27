package pt.ubi.pdm.pocketdoctor.hospital;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

import pt.ubi.pdm.pocketdoctor.R;

public class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder> {

    public interface OnHospitalClick {
        void onClick(Hospital hospital);
    }

    private List<Hospital> lista;
    private OnHospitalClick listener;

    public HospitalAdapter(List<Hospital> lista, OnHospitalClick listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void updateList(List<Hospital> novaLista) {
        this.lista = novaLista;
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
        Hospital h = lista.get(position);

        holder.hospitalNome.setText(h.getNome());
        holder.hospitalMorada.setText(h.getMorada());

      //  String dist = String.format(Locale.getDefault(), "%.1f km", h.getDistanciaKm());
       // holder.hospitalDistancia.setText(dist);




        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(h);
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    static class HospitalViewHolder extends RecyclerView.ViewHolder {
        TextView hospitalNome, hospitalMorada, hospitalDistancia, hospitalRating;

        public HospitalViewHolder(@NonNull View itemView) {
            super(itemView);
            hospitalNome = itemView.findViewById(R.id.hospitalNome);
            hospitalMorada = itemView.findViewById(R.id.hospitalMorada);
            hospitalDistancia = itemView.findViewById(R.id.hospitalDistancia);


        }
    }
}
