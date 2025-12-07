package pt.ubi.pdm.pocketdoctor.hospital;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.R;

public class EspecialidadeAdapter extends RecyclerView.Adapter<EspecialidadeAdapter.EspecialidadeViewHolder> {

    public interface OnEspecialidadeClick {
        void onClick(Especialidades especialidade);
    }

    private List<Especialidades> especialidades;
    private OnEspecialidadeClick listener;
    private int especialidadeSelecionada = RecyclerView.NO_POSITION;

    private Map<String, Integer> mapa = new HashMap<>();

    public EspecialidadeAdapter(List<Especialidades> lista, OnEspecialidadeClick listener) {
        this.especialidades = lista;
        this.listener = listener;
    }

    public void atualizarMedicos(Map<String, Integer> novoMapa) {
        this.mapa = novoMapa;
        notifyDataSetChanged();
    }

    public void limparSelecao() {
        int antigaEsp = especialidadeSelecionada;
        especialidadeSelecionada = RecyclerView.NO_POSITION;
        if (antigaEsp != RecyclerView.NO_POSITION){
            notifyItemChanged(antigaEsp);
        }
    }

    public void updateList(List<Especialidades> novaLista) {
        this.especialidades = novaLista;
        especialidadeSelecionada = RecyclerView.NO_POSITION;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public EspecialidadeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_especialidade, parent, false);
        return new EspecialidadeViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull EspecialidadeViewHolder holder, int position) {
        Especialidades especialidade = especialidades.get(position);

        holder.tvEspecialidadeNome.setText(especialidade.getNome());

        Integer total = mapa.get(especialidade.getId());

        if (total == null) {
            holder.tvEspecialidadeDetalhes.setText("A carregar...");
        } else if (total == 0) {
            holder.tvEspecialidadeDetalhes.setText("Nenhum médico disponível");
        } else {
            holder.tvEspecialidadeDetalhes.setText(total + " médicos disponíveis");
        }



        Glide.with(holder.itemView.getContext())
                .load(especialidade.getIconUrl())
                .into(holder.iconEspecialidade);

        int selecionado = Color.parseColor("#F0F8FF");
        int notSelecionado = Color.parseColor("#FFFFFFFF");
        int corTexto = Color.parseColor("#191970");

        if (position == especialidadeSelecionada) {
            holder.cardEspecialidade.setCardBackgroundColor(selecionado);
            holder.tvEspecialidadeNome.setTextColor(corTexto);
        } else {
            holder.cardEspecialidade.setCardBackgroundColor(notSelecionado);
            holder.tvEspecialidadeNome.setTextColor(corTexto);
        }

        holder.cardEspecialidade.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            int oldPos = especialidadeSelecionada;
            especialidadeSelecionada = pos;

            if (oldPos != RecyclerView.NO_POSITION) notifyItemChanged(oldPos);
            notifyItemChanged(pos);

            if (listener != null) listener.onClick(especialidades.get(pos));
        });
    }

    @Override
    public int getItemCount() {
        return especialidades != null ? especialidades.size() : 0;
    }

    static class EspecialidadeViewHolder extends RecyclerView.ViewHolder {
        TextView tvEspecialidadeNome, tvEspecialidadeDetalhes;
        ImageView iconEspecialidade;
        CardView cardEspecialidade;

        public EspecialidadeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEspecialidadeNome = itemView.findViewById(R.id.tvEspecialidadeNome);
            tvEspecialidadeDetalhes = itemView.findViewById(R.id.tvEspecialidadeDetalhes);
            iconEspecialidade = itemView.findViewById(R.id.iconEspecialidade);
            cardEspecialidade = itemView.findViewById(R.id.cardEspecialidade);
        }
    }
}
