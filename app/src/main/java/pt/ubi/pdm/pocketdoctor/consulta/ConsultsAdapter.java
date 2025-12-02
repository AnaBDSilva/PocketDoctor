package pt.ubi.pdm.pocketdoctor.consulta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.HomeFragment;
import pt.ubi.pdm.pocketdoctor.R;

//need to put everything about consult right after creating the class
public class ConsultsAdapter extends RecyclerView.Adapter<ConsultsAdapter.ViewHolder> {
    Context context;
    private ArrayList<Consulta> consult;

    public ConsultsAdapter(Context context, ArrayList<Consulta> consult) {
        this.context = context;
        this.consult = consult;
    }

    @NonNull
    @Override
    public ConsultsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_consult, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ConsultsAdapter.ViewHolder holder, int position) {
        holder.TVname.setText(consult.get(position).getCategoria());
        holder.TVdate.setText(consult.get(position).getDataFormatada().toString());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppCompatActivity activity = (AppCompatActivity) v.getContext();

                activity.getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new EditConsultFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        return consult.size();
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
