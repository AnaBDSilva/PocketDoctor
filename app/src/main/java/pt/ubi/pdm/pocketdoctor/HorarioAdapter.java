package pt.ubi.pdm.pocketdoctor;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HorarioAdapter extends RecyclerView.Adapter<HorarioAdapter.HorarioViewHolder> {

    public interface OnHoraClickListener {
        void onHoraClick(String hora);
    }

    private List<String> horas;
    private OnHoraClickListener listener;

    private int selectedPosition = -1; // horário selecionado (-1 = nenhum)

    public HorarioAdapter(List<String> horas, OnHoraClickListener listener) {

        // 🟦 ORDENAR HORAS AUTOMATICAMENTE (09:00, 10:00, 11:00…)
        Collections.sort(horas, Comparator.comparing(h -> h));

        this.horas = horas;
        this.listener = listener;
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
        holder.bind(horas.get(position), position);
    }

    @Override
    public int getItemCount() {
        return horas.size();
    }

    class HorarioViewHolder extends RecyclerView.ViewHolder {

        TextView tvHora;
        MaterialCardView card;

        public HorarioViewHolder(@NonNull View itemView) {
            super(itemView);

            tvHora = itemView.findViewById(R.id.tvHora);
            card = (MaterialCardView) itemView; // o card é o root do layout
        }

        public void bind(String hora, int position) {

            tvHora.setText(hora);

            // 🟥 ESTILO QUANDO NÃO ESTÁ SELECIONADO
            card.setCardBackgroundColor(Color.WHITE);

            // 🟦 ESTILO QUANDO ESTÁ SELECIONADO
            if (selectedPosition == position) {
                card.setCardBackgroundColor(itemView.getResources().getColor(R.color.midnight_blue));
                tvHora.setTextColor(Color.WHITE);
            } else {
                card.setCardBackgroundColor(Color.WHITE);
                tvHora.setTextColor(itemView.getResources().getColor(R.color.midnight_blue));
            }

            // CLICK → seleciona hora
            itemView.setOnClickListener(v -> {
                int oldPosition = selectedPosition;
                selectedPosition = position;

                notifyItemChanged(oldPosition);
                notifyItemChanged(position);

                if (listener != null) listener.onHoraClick(hora);
            });
        }
    }
}
