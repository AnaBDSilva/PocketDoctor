package pt.ubi.pdm.pocketdoctor;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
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


    private int selectedPosition = -1;

    public HorarioAdapter(List<String> horas, OnHoraClickListener listener) {

        Collections.sort(horas, new Comparator<String>() {
            @Override
            public int compare(String h1, String h2) {
                return h1.compareTo(h2);
            }
        });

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
        MaterialCardView cardViewHora;

        public HorarioViewHolder(@NonNull View itemView) {
            super(itemView);

            tvHora = itemView.findViewById(R.id.tvHora);
            cardViewHora = itemView.findViewById(R.id.cardViewHora);
        }

        public void bind(final String hora, final int position) {


            tvHora.setText(hora);
            int selecionado= Color.parseColor("#6495ED");
            int notSelecionado= Color.parseColor("#B0C4DE");
            int corTexto=Color.parseColor("#191970");


            if (selectedPosition == position) {
                cardViewHora.setBackgroundTintList(ColorStateList.valueOf(selecionado));
                tvHora.setTextColor(corTexto);
            } else {
                cardViewHora.setBackgroundTintList(ColorStateList.valueOf(notSelecionado));
                tvHora.setTextColor(corTexto);
            }

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int oldPosition = selectedPosition;
                    selectedPosition = position;

                    notifyItemChanged(oldPosition);
                    notifyItemChanged(position);

                    if (listener != null) {
                        listener.onHoraClick(hora);
                    }
                }
            });
        }
    }

    public void updateList(List<String> novasHoras) {

        Collections.sort(novasHoras, new Comparator<String>() {
            @Override
            public int compare(String h1, String h2) {
                return h1.compareTo(h2);
            }
        });

        this.horas = novasHoras;
        selectedPosition = -1;
        notifyDataSetChanged();
    }
}
