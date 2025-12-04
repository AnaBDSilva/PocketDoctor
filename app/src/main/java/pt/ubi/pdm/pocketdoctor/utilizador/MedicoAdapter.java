package pt.ubi.pdm.pocketdoctor.utilizador;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.utilizador.classes.Medico;

public class MedicoAdapter extends RecyclerView.Adapter<MedicoAdapter.MedicoViewHolder> {

    public interface OnMedicoClickListener {
        void onMedicoClick(Medico medico);
    }

    private List<Medico> medicos;
    private OnMedicoClickListener listener;

    private int medicoSelecionado = RecyclerView.NO_POSITION;

    public MedicoAdapter(List<Medico> medicos, OnMedicoClickListener listener) {
        this.medicos = medicos;
        this.listener = listener;
    }

    // limpar
    public void limparSelecao() {
        int angigoMed = medicoSelecionado;
        medicoSelecionado = RecyclerView.NO_POSITION;
        if (angigoMed != RecyclerView.NO_POSITION) {
            notifyItemChanged(angigoMed);
        }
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

        int selecionado = Color.parseColor("#F0F8FF");
        int notSelecionado = Color.parseColor("#FFFFFFFF");
        int corTexto = Color.parseColor("#191970");

        // -- ALTERA A UI CONFORME ESTÁ SELECIONADO OU NÃO --
        if (position == medicoSelecionado) {
            holder.cardMedico.setCardBackgroundColor(selecionado);
        } else {
            holder.cardMedico.setCardBackgroundColor(notSelecionado);
        }

        holder.tvNome.setTextColor(corTexto);
        holder.tvMedicoEsp.setTextColor(corTexto);

        holder.cardMedico.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            int oldPosition = medicoSelecionado;

            // Atualizar item selecionado
            medicoSelecionado = pos;

            // Atualizar UI anterior e atual
            if (oldPosition != RecyclerView.NO_POSITION) notifyItemChanged(oldPosition);
            notifyItemChanged(pos);

            if (listener != null) listener.onMedicoClick(medico);
        });
    }

    @Override
    public int getItemCount() {
        return medicos != null ? medicos.size() : 0;
    }

    class MedicoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvMedicoEsp;
        CardView cardMedico;

        public MedicoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvMedicoNome);
            tvMedicoEsp = itemView.findViewById(R.id.tvMedicoEsp);
            cardMedico = itemView.findViewById(R.id.cardMedico);
        }

        public void bind(Medico medico) {
            String nome = medico.getNome().trim();
            String titulo = nome.endsWith("a") ? "Dra. " : "Dr. ";
            tvNome.setText(titulo + nome);
            tvMedicoEsp.setText(medico.getEspecialidade());
        }
    }

    public void updateList(List<Medico> novaLista) {
        this.medicos = novaLista;
        medicoSelecionado = RecyclerView.NO_POSITION; // 🔥 LIMPA SELEÇÃO AO TROCAR LISTA
        notifyDataSetChanged();
    }
}
