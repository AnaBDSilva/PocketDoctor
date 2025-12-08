package pt.ubi.pdm.pocketdoctor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;

public class InicioMedicoAdapter extends RecyclerView.Adapter<InicioMedicoAdapter.ViewHolder> {

    private List<Consulta> consultasList;

    private Map<String, String> hospitalNames = new HashMap<>();

    private boolean isTodayMode = false;
    private OnConsultClickListener listener;

    public interface OnConsultClickListener {
        void onBtnClick(Consulta consulta); // Pass the specific object clicked
    }

    public InicioMedicoAdapter(List<Consulta> list, OnConsultClickListener listener) {
        this.consultasList = list;
        this.listener = listener; // Connect the listener
    }

    public void setTodayMode(boolean isToday) {
        this.isTodayMode = isToday;
        // We don't notify here, because updateList usually comes right after
    }

    public void setNomesHospitais(Map<String, String> names) {
        this.hospitalNames = names;
        notifyDataSetChanged(); // Refresh the list when names arrive
    }

    public void updateList(List<Consulta> newList) {
        this.consultasList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_consult, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Consulta consulta = consultasList.get(position);

        holder.TVname.setText(consulta.getCategoria());
        holder.TVdate.setText(consulta.getDataSozinhaFormatada());
        holder.TVtime.setText(consulta.getHoraFormatada());

        String idHospital = consulta.getIdHospital();
        String nomeReal = hospitalNames.getOrDefault(idHospital, idHospital);

        // On doctor view, we display the Patient ID or descriptive text
        holder.TVmedico.setText("Extra: " + consulta.getInfoAdicional());
        holder.TVhospital.setText(nomeReal);

        if (isTodayMode) {
            holder.btnStartConsult.setVisibility(View.VISIBLE);
            holder.btnStartConsult.setOnClickListener(v -> {
                // Trigger the listener in the Fragment
                if (listener != null) {
                    listener.onBtnClick(consulta);
                }
            });
        } else {
            holder.btnStartConsult.setVisibility(View.GONE);
            holder.btnStartConsult.setOnClickListener(null); // Cleanup
        }
    }

    @Override
    public int getItemCount() {
        return consultasList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVname, TVmedico, TVhospital, TVdate, TVtime;
        Button btnStartConsult;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVname = itemView.findViewById(R.id.TVname);
            TVmedico = itemView.findViewById(R.id.TVmedico);
            TVhospital = itemView.findViewById(R.id.TVhospital);
            TVdate = itemView.findViewById(R.id.TVdate);
            TVtime = itemView.findViewById(R.id.TVtime);

            btnStartConsult = itemView.findViewById(R.id.btnStartConsult);
        }
    }
}