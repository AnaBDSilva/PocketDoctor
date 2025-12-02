package pt.ubi.pdm.pocketdoctor.utilizador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;

public class MedicoAdapter extends RecyclerView.Adapter<MedicoAdapter.MedicoViewHolder> {

    public interface OnMedicoClickListener {
        void onMedicoClick(Medico medico);

    }

    private List<Medico> medicos;
    private OnMedicoClickListener listener;

    public MedicoAdapter(List<Medico> medicos, OnMedicoClickListener listener) {
        this.medicos = medicos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MedicoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_medicos, parent, false);
        return new MedicoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicoViewHolder holder, int position) {
        Medico medico = medicos.get(position);
        holder.bind(medico);
    }

    @Override
    public int getItemCount() {
        return medicos.size();
    }

    class MedicoViewHolder extends RecyclerView.ViewHolder {

        TextView tvNome;
        TextView tvMedicoEsp;

        public MedicoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvMedicoNome);
            tvMedicoEsp = itemView.findViewById(R.id.tvMedicoEsp);
        }

        public void bind(Medico medico) {

            String nome = medico.getNome().trim();

            String titulo = nome.endsWith("a") ? "Dra. " : "Dr. ";

            tvNome.setText(titulo + nome);
            tvMedicoEsp.setText(medico.getEspecialidade());

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onMedicoClick(medico);
            });
        }
    }

    public void updateList(List<Medico> novaLista) {
        this.medicos = novaLista;
        notifyDataSetChanged();
    }
}
