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
import java.util.List;

import pt.ubi.pdm.pocketdoctor.HomeFragment;
import pt.ubi.pdm.pocketdoctor.R;

//need to put everything about consults right after creating the class
public class ConsultsAdapter extends RecyclerView.Adapter<ConsultsAdapter.ViewHolder> {
    Context context;
    private ArrayList<ConsultaDetalhada> consults = new ArrayList<>();

    private boolean displayInfoAdicional;

    public ConsultsAdapter(Context context) {
        this.context = context;
        this.displayInfoAdicional = false; //padrão
    }

    //Só chamar quando 2o arg é true para mostrar a informação adicional no TV do
    //Nome do médico
    public ConsultsAdapter(Context context, boolean displayInfoAdicional) {
        this.context = context;
        this.displayInfoAdicional = displayInfoAdicional;
    }

    public void setConsultas(ArrayList<ConsultaDetalhada> novasConsultas) {
        this.consults = novasConsultas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ConsultsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_consult, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ConsultsAdapter.ViewHolder holder, int position) {
        ConsultaDetalhada consult = consults.get(position);

        holder.TVname.setText(consult.getCategoria());

        if (displayInfoAdicional) {
            holder.TVmedico.setText(consult.getInfoAdicional());
        } else {
            holder.TVmedico.setText(consult.getNomeMedico());
        }
        holder.TVhospital.setText(consult.getNomeHospital());
        holder.TVdate.setText(consult.getData());
        holder.TVtime.setText(consult.getHora());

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
        return consults.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVname;
        TextView TVmedico;
        TextView TVhospital;
        TextView TVdate;
        TextView TVtime;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVname = itemView.findViewById(R.id.TVname);
            TVmedico = itemView.findViewById(R.id.TVmedico);
            TVhospital = itemView.findViewById(R.id.TVhospital);
            TVdate = itemView.findViewById(R.id.TVdate);
            TVtime = itemView.findViewById(R.id.TVtime);
        }
    }
}
