package pt.ubi.pdm.pocketdoctor.medicamento;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import pt.ubi.pdm.pocketdoctor.R;


public class AddMedsAdapter extends RecyclerView.Adapter<AddMedsAdapter.ViewHolder> {
    Context context;
    private List<MedicamentosDosPacientes> meds = new ArrayList<>();
    public AddMedsAdapter(Context context, List<MedicamentosDosPacientes> meds) {
        this.context = context;
        this.meds = meds;
    }

    public void setMeds(ArrayList<MedicamentosDosPacientes> novasConsultas) {
        this.meds = novasConsultas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AddMedsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_add_meds, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddMedsAdapter.ViewHolder holder, int position) {
        MedicamentosDosPacientes med = meds.get(position);

        holder.TVdescricaoMedicamento.setText(med.getNome() + " (" + med.getDosagem() + ")");
    }


    @Override
    public int getItemCount() {
        return meds.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVdescricaoMedicamento;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVdescricaoMedicamento = itemView.findViewById(R.id.TVdescricaoMedicamento);
        }
    }
}
