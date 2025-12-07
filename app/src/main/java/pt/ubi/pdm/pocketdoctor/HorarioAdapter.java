package pt.ubi.pdm.pocketdoctor;


import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import com.google.android.material.card.MaterialCardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HorarioAdapter extends RecyclerView.Adapter<HorarioAdapter.HorarioViewHolder> {

    public interface OnHoraClickListener {
        void onHoraClick(String hora);
    }

    private List<String> horas;
    private OnHoraClickListener listener;
    private List<String> horasOcupadas = new ArrayList<>();
    private int horaSelecionada = RecyclerView.NO_POSITION;

    public HorarioAdapter(List<String> horas, OnHoraClickListener listener) {
        if (horas == null) horas = new ArrayList<>();

        Collections.sort(horas, new Comparator<String>() {
            @Override
            public int compare(String h1, String h2) {
                return h1.compareTo(h2);
            }
        });

        this.horas = horas;
        this.listener = listener;
    }

    public void limparSelecao() {
        int horaAntiga = horaSelecionada;
        horaSelecionada = RecyclerView.NO_POSITION;
        if (horaAntiga  != RecyclerView.NO_POSITION){
            notifyItemChanged(horaAntiga);
        }
    }

    public void updateList(List<String> novasHoras) {
        if (novasHoras == null) novasHoras = new ArrayList<>();

        Collections.sort(novasHoras, new Comparator<String>() {
            @Override
            public int compare(String h1, String h2) {
                return h1.compareTo(h2);
            }
        });

        this.horas = novasHoras;
        horaSelecionada = RecyclerView.NO_POSITION;
        notifyDataSetChanged();
    }
    public void updateListComHorasOcupadas(List<String> todasHoras, List<String> horasOcupadas) {
        if (todasHoras == null) todasHoras = new ArrayList<>();
        if (horasOcupadas == null) horasOcupadas = new ArrayList<>();

        Collections.sort(todasHoras);

        this.horas = todasHoras;
        this.horasOcupadas = horasOcupadas;

        horaSelecionada = RecyclerView.NO_POSITION;
        notifyDataSetChanged();
    }



    @NonNull
    @Override
    public HorarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_horario, parent, false);
        return new HorarioViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HorarioViewHolder holder, int position) {
        String hora = horas.get(position);
        holder.tvHora.setText(hora);
        boolean ocupada =horasOcupadas.contains(hora);

        int selecionado = Color.parseColor("#F0F8FF");
        int notSelecionado = Color.parseColor("#FFFFFFFF");
        int corTexto = Color.parseColor("#191970");
        int corOcupado = Color.parseColor("#E0E0E0");

        //quando a hora estiver ocupada
        if (ocupada) {
            holder.cardViewHora.setCardBackgroundColor(corOcupado);
            holder.tvHora.setTextColor(Color.GRAY);

            holder.cardViewHora.setEnabled(false);
            holder.cardViewHora.setClickable(false);
            return; // IMPORTANTÍSSIMO
        }

        //Se a hora não estiver  ocupada
        holder.cardViewHora.setEnabled(true);
        holder.cardViewHora.setClickable(true);


        if (horaSelecionada == position) {
            holder.cardViewHora.setCardBackgroundColor(selecionado);
            holder.tvHora.setTextColor(corTexto);
        } else {
            holder.cardViewHora.setCardBackgroundColor(notSelecionado);
            holder.tvHora.setTextColor(corTexto);
        }


        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            int old = horaSelecionada;
            horaSelecionada = pos;

            if (old != RecyclerView.NO_POSITION) notifyItemChanged(old);
            notifyItemChanged(pos);

            if (listener != null) listener.onHoraClick(horas.get(pos));
        });
    }

    @Override
    public int getItemCount() {
        return horas != null ? horas.size() : 0;
    }

    static class HorarioViewHolder extends RecyclerView.ViewHolder {

        TextView tvHora;
        MaterialCardView cardViewHora;

        public HorarioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHora = itemView.findViewById(R.id.tvHora);
            cardViewHora = itemView.findViewById(R.id.cardViewHora);
        }
    }
}
