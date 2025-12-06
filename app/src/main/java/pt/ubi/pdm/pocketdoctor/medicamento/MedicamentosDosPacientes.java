package pt.ubi.pdm.pocketdoctor.medicamento;

import android.icu.text.SimpleDateFormat;

import java.util.Date;
import java.util.Locale;

public class MedicamentosDosPacientes {
    private String idMedico;
    private String idPaciente;
    private double dosagem;
    //maybe arraylist of strings no caso de adicionar novas instru
    private String instrucoes;
    private String nome;
    private Date dataLimite;
    private String idConsulta;  // obrigatório


    public MedicamentosDosPacientes() {
        this.idMedico = "";
        this.idPaciente = "";
        this.dosagem = 0.0;
        this.instrucoes = "";
        this.nome = "";
        this.dataLimite = new Date();
    }
    public MedicamentosDosPacientes(String idMedico, String idPaciente, double dosagem, String instrucoes, String nome, Date dataLimite) {
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.dosagem = dosagem;
        this.instrucoes = instrucoes;
        this.nome = nome;
        this.dataLimite = dataLimite;
    }

    public String getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(String idMedico) {
        this.idMedico = idMedico;
    }

    public String getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(String idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }

    public double getDosagem() {
        return dosagem;
    }

    public void setDosagem(double dosagem) {
        this.dosagem = dosagem;
    }

    public String getInstrucoes() {
        return instrucoes;
    }

    public void setInstrucoes(String instrucoes) {
        this.instrucoes = instrucoes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(Date dataLimite) {
        this.dataLimite = dataLimite;
    }

    public String getDataFormatada() {
        if (dataLimite == null) return "Sem data";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.format(dataLimite);
    }


    @Override
    public String toString() {
        return "MedicamentosDosPacientes{" +
                "idMedico=" + idMedico +
                ", idPaciente=" + idPaciente +
                ", dosagem=" + dosagem +
                ", instrucoes='" + instrucoes + '\'' +
                ", nome='" + nome + '\'' +
                ", dataLimite=" + dataLimite +
                '}';
    }
}
