package pt.ubi.pdm.pocketdoctor.consulta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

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
