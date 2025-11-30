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

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.Consulta;
import pt.ubi.pdm.pocketdoctor.consulta.EditConsultFragment;

//need to put everything about exam right after creating the class
public class ExamsAdapter extends RecyclerView.Adapter<ExamsAdapter.ViewHolder> {
    Context context;
    private ArrayList<Exame> exam;

    public ExamsAdapter(Context context, ArrayList<Exame> exam) {
        this.context = context;
        this.exam = exam;
    }

    @NonNull
    @Override
    public ExamsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_exam, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExamsAdapter.ViewHolder holder, int position) {
        holder.TVname.setText(exam.get(position).getTipoExame());
        holder.TVdate.setText(exam.get(position).getDataFormatada().toString());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppCompatActivity activity = (AppCompatActivity) v.getContext();

                activity.getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new EditExamFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        return exam.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVname;
        TextView TVdate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVdate = itemView.findViewById(R.id.TVdata);
            TVname = itemView.findViewById(R.id.TVname);
        }
    }
}
