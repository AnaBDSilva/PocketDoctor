package pt.ubi.pdm.pocketdoctor.hospital;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;

public class EspecialidadeAdapter extends RecyclerView.Adapter<EspecialidadeAdapter.EspecialidadeViewHolder> {

    public interface OnEspecialidadeClick {
        void onClick(String especialidade);
    }

    private List<String> lista;
    private OnEspecialidadeClick listener;

    public EspecialidadeAdapter(List<String> lista, OnEspecialidadeClick listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void updateList(List<String> novaLista) {
        this.lista = novaLista;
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
        String especialidade = lista.get(position);

        holder.tvEspecialidadeNome.setText(especialidade);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(especialidade);
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    static class EspecialidadeViewHolder extends RecyclerView.ViewHolder {
        TextView tvEspecialidadeNome, tvEspecialidadeDetalhes;

        public EspecialidadeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEspecialidadeNome = itemView.findViewById(R.id.tvEspecialidadeNome);
            tvEspecialidadeDetalhes= itemView.findViewById(R.id.tvEspecialidadeDetalhes);
        }
    }
}

