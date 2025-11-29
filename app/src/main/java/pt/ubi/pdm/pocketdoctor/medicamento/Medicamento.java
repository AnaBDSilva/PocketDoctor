package pt.ubi.pdm.pocketdoctor.medicamento;

import android.icu.text.SimpleDateFormat;

import java.util.Date;
import java.util.Locale;

public class Medicamento {
    private int idMedico;
    private int idPaciente;
    private double dosagem;
    //maybe arraylist of strings no caso de adicionar novas instru
    private String instrucoes;
    private String nome;
    private Date dataLimite;

    private String idConsulta;  // obrigatório


    public Medicamento() {
        this.idMedico = 0;
        this.idPaciente = 0;
        this.dosagem = 0.0;
        this.instrucoes = "";
        this.nome = "";
        this.dataLimite = new Date();
    }
    public Medicamento(int idMedico, int idPaciente, double dosagem, String instrucoes, String nome, Date dataLimite) {
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.dosagem = dosagem;
        this.instrucoes = instrucoes;
        this.nome = nome;
        this.dataLimite = dataLimite;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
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
        if (this.dataLimite == null) {
            return "Data Indisponível";
        }
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        return formatter.format(this.dataLimite);
    }

    @Override
    public String toString() {
        return "Medicamento{" +
                "idMedico=" + idMedico +
                ", idPaciente=" + idPaciente +
                ", dosagem=" + dosagem +
                ", instrucoes='" + instrucoes + '\'' +
                ", nome='" + nome + '\'' +
                ", dataLimite=" + dataLimite +
                '}';
    }
}
