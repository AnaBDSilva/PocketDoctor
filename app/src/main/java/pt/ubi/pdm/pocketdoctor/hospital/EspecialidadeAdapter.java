package pt.ubi.pdm.pocketdoctor.hospital;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import com.bumptech.glide.Glide;


import pt.ubi.pdm.pocketdoctor.R;

public class EspecialidadeAdapter extends RecyclerView.Adapter<EspecialidadeAdapter.EspecialidadeViewHolder> {

    public interface OnEspecialidadeClick {
        void onClick(Especialidades especialidade);
    }

    private List<Especialidades> especialidades;
    private OnEspecialidadeClick listener;
    private int especialidadeSelecionada=RecyclerView.NO_POSITION;

    public EspecialidadeAdapter(List<Especialidades> lista, OnEspecialidadeClick listener) {
        this.especialidades = lista;
        this.listener = listener;
    }

    public void updateList(List<Especialidades> novaLista) {
        this.especialidades = novaLista;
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
        //CArregar a imagem com Glide
       Glide.with(holder.itemView.getContext())
                .load(especialidade.getIconUrl())
                .into(holder.iconEspecialidade);


        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(especialidade);
        });
    }

    @Override
    public int getItemCount() {
        return especialidades != null ? especialidades.size() : 0;
    }

    static class EspecialidadeViewHolder extends RecyclerView.ViewHolder {
        TextView tvEspecialidadeNome;
        ImageView iconEspecialidade;

        public EspecialidadeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEspecialidadeNome = itemView.findViewById(R.id.tvEspecialidadeNome);
            iconEspecialidade=itemView.findViewById(R.id.iconEspecialidade);

        }
    }
}

