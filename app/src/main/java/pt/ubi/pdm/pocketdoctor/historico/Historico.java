package pt.ubi.pdm.pocketdoctor.historico;

import java.util.ArrayList;
import java.util.Objects;

import pt.ubi.pdm.pocketdoctor.consulta.classes.Consulta;

public class Historico {

    private ArrayList<String> medicamentos;
    private ArrayList<Consulta>consultas;
    private ArrayList<String>exames;




    public Historico(){
        this.medicamentos=new ArrayList<>();
        this.consultas=new ArrayList<>();
        this.exames=new ArrayList<>();

    }


    //Getter e setters
    public ArrayList<String> getMedicamentos() {
        return medicamentos;
    }
    public void setMedicamentos(ArrayList<String> medicamentos) {
        this.medicamentos = medicamentos;
    }

    public ArrayList<Consulta> getConsultas() {
        return consultas;
    }
    public void setConsultas(ArrayList<Consulta> consultas) {
        this.consultas = consultas;
    }
    public ArrayList<String> getExames() {
        return exames;
    }
    public void setExames(ArrayList<String> exames) {
        this.exames = exames;
    }

    //ToString


    @Override
    public String toString() {
        return "Historico{" +
                "medicamentos=" + medicamentos +
                ", consultas=" + consultas +
                ", exames=" + exames +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Historico historico = (Historico) o;
        return Objects.equals(medicamentos, historico.medicamentos) && Objects.equals(consultas, historico.consultas) && Objects.equals(exames, historico.exames);
    }

    @Override
    public int hashCode() {
        return Objects.hash(medicamentos, consultas, exames);
    }
}
