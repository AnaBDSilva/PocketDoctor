package pt.ubi.pdm.pocketdoctor.consulta;

import android.app.AlertDialog;
import android.app.MediaRouteButton;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import pt.ubi.pdm.pocketdoctor.R;
import pt.ubi.pdm.pocketdoctor.consulta.classes.ConsultaDetalhada;
import pt.ubi.pdm.pocketdoctor.database.ConsultDBHelper;

//need to put everything about consults right after creating the class
public class ConsultsAdapter extends RecyclerView.Adapter<ConsultsAdapter.ViewHolder> {
    Context context;
    private ArrayList<ConsultaDetalhada> consults = new ArrayList<>();
    private String idDaConsultaACancelar = null;

    private boolean displayInfoAdicional;

    public ConsultsAdapter(Context context) {
        this.context = context;
        this.displayInfoAdicional = false; //padrão
    }

    //Só chamar quando 2o arg é true para mostrar a informação adicional no TV do
    //lugar da TV do Nome do médico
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

        boolean isEmExclusao = consult.getId().equals(idDaConsultaACancelar);

        if (isEmExclusao) {
            holder.BTdelete.setVisibility(View.VISIBLE);
            holder.itemView.setAlpha(0.6f);
            holder.BTdelete.setAlpha(1.0f);
            holder.TVhospital.setText(consult.getData() + " " + consult.getHora());
            holder.TVdate.setText("");
            holder.TVtime.setText("");
        } else {
            holder.BTdelete.setVisibility(View.GONE);
            holder.itemView.setAlpha(1.0f);
            holder.TVhospital.setText(consult.getNomeHospital());
            holder.TVdate.setText(consult.getData());
            holder.TVtime.setText(consult.getHora());
        }


        //para abrir a parte de editar a determinada consulta
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppCompatActivity activity = (AppCompatActivity) v.getContext();

                String idDaConsulta = consult.getId();

                EditConsultFragment destinoFragment = EditConsultFragment.newInstance(idDaConsulta);

                activity.getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, destinoFragment)
                        .addToBackStack(null)
                        .commit();
            }
        });

        if(!consult.faltaMenosDoisDiasParaConsulta()){
            //se segurar a consulta aparece a opção de eliminar a mesma
            //só aparece se for possivel cancelar a consulta
            holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    String currentId = consult.getId();

                    if (currentId.equals(idDaConsultaACancelar)) {
                        setIdDaConsultaACancelar(null);
                    } else {
                        setIdDaConsultaACancelar(currentId);
                    }

                    holder.BTdelete.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            mostrarDialogoDeConfirmacao(consult.getId());
                        }
                    });
                    return true;
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return consults.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView TVname, TVmedico, TVhospital, TVdate, TVtime;
        ImageButton BTdelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            TVname = itemView.findViewById(R.id.TVname);
            TVmedico = itemView.findViewById(R.id.TVmedico);
            TVhospital = itemView.findViewById(R.id.TVhospital);
            TVdate = itemView.findViewById(R.id.TVdate);
            TVtime = itemView.findViewById(R.id.TVtime);
            BTdelete = itemView.findViewById(R.id.BTdelete);
        }
    }

    public void setIdDaConsultaACancelar(String consultId) {
        this.idDaConsultaACancelar = consultId;
        notifyDataSetChanged();
    }

    private void mostrarDialogoDeConfirmacao(String idConsulta){
        if (!(context instanceof AppCompatActivity)) {
            System.err.println("O contexto não é uma Activity e o diálogo não pode ser mostrado.");
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(context);

        builder.setTitle("Confirmar Cancelamento");
        builder.setMessage("Tem certeza que deseja cancelar esta consulta?\nEsta ação não pode ser desfeita.");

        builder.setPositiveButton("Sim", (dialog, which) -> {
            cancelarConsulta(idConsulta);
            setIdDaConsultaACancelar(null);
        });

        builder.setNegativeButton("Não", (dialog, which) -> {
            System.out.println("Ação cancelada.");
        });

        builder.setCancelable(true);
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void cancelarConsulta(String consultaId){
        for (int i = 0; i < consults.size(); i++) {
            if (consults.get(i).getId().equals(consultaId)) {
                consults.remove(i);
                notifyItemRemoved(i);
                notifyItemRangeChanged(i, consults.size());
                ConsultDBHelper.getInstance().cancelarConsulta(consultaId, context);
                setIdDaConsultaACancelar(null);
                return;
            }
        }
    }
}
