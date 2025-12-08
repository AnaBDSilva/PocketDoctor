package pt.ubi.pdm.pocketdoctor.exame;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.database.HospitalDBHelper;

public class ExamsAdapter extends RecyclerView.Adapter<ExamsAdapter.ViewHolder> {
    Context context;
    private List<Exame> exams;

    public ExamsAdapter(Context context, List<Exame> exams) {
        this.context = context;
        this.exams = exams;
    }

    @NonNull
    @Override
    public ExamsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_exams, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExamsAdapter.ViewHolder holder, int position) {
        Exame exam = exams.get(position);

        holder.TVnomeExame.setText(exam.getTipoExame());

        if (exam.getInstrucoes() != null && !exam.getInstrucoes().isEmpty()) {
            holder.TVinstrucoesExame.setText(exam.getInstrucoes());
        } else {
            holder.TVinstrucoesExame.setText("Sem instruções adicionais.");
        }

        String est = exam.getEstado();
        String estado;
        if(est.equals("0"))
            estado = "Pendente";
        else
            estado = "Realizado";

        holder.TVestadoExame.setText(estado);

        if ("Realizado".equalsIgnoreCase(estado)) {
            holder.TVestadoExame.setTextColor(Color.parseColor("#4CAF50"));
        } else {
            holder.TVestadoExame.setTextColor(Color.parseColor("#FF9800"));
        }

        holder.BTconcluir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HospitalDBHelper.getInstance().atualizarEstadoExame(exam.getIdExame(), "1", v.getContext());
            }
        });
    }

    @Override
    public int getItemCount() {
        return exams.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVnomeExame, TVestadoExame, TVinstrucoesExame;
        AppCompatButton BTconcluir;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVnomeExame = itemView.findViewById(R.id.TVnomeExame);
            TVestadoExame = itemView.findViewById(R.id.TVestadoExame);
            TVinstrucoesExame = itemView.findViewById(R.id.TVinstrucoesExame);
            BTconcluir = itemView.findViewById(R.id.BTconcluir);
        }
    }
}