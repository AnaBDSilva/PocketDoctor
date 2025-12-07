package pt.ubi.pdm.pocketdoctor.exame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;

//need to put everything about exam right after creating the class
public class AddExamsAdapter extends RecyclerView.Adapter<AddExamsAdapter.ViewHolder> {
    Context context;
    private List<Exame> exams;

    public AddExamsAdapter(Context context, List<Exame> exam) {
        this.context = context;
        this.exams = exam;
    }

    @NonNull
    @Override
    public AddExamsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_add_exams, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddExamsAdapter.ViewHolder holder, int position) {
        Exame exam = exams.get(position);
        holder.TVdescricaoExames.setText(exam.getTipoExame());
    }

    @Override
    public int getItemCount() {
        return exams.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVdescricaoExames;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVdescricaoExames = itemView.findViewById(R.id.TVdescricaoExames);
        }
    }
}
