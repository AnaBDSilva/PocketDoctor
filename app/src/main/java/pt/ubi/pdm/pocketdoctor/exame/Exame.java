package pt.ubi.pdm.pocketdoctor.exame;

import android.icu.text.SimpleDateFormat;

import com.google.firebase.firestore.Exclude;

import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;

public class Exame {
    // Atributos
    private String tipoExame;
    private String ficheiro; // caminho para a foto/ficheiro
    private String idPaciente;
    private String idMedico;
    private String idConsulta, instrucoes, justificacao;
    private String estado; // 0 - pendente, 1 - concluído
    private String idExame;

    // Construtor vazio
    public Exame() {
    }

    // Construtor completo
    public Exame(String tipoExame,
                 String ficheiro, String idPaciente, String idMedico, String estado) {
        this.tipoExame = tipoExame;
        this.ficheiro = ficheiro;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.estado = estado;
        this.instrucoes = "";
        this.justificacao = "";
    }

    public Exame(String tipoExame, String ficheiro, String idPaciente, String idMedico, String idConsulta, String instrucoes, String justificacao, String estado) {
        this.tipoExame = tipoExame;
        this.ficheiro = ficheiro;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.idConsulta = idConsulta;
        this.instrucoes = instrucoes;
        this.justificacao = justificacao;
        this.estado = estado;
    }

    // Getters e Setters

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoExame() {
        return tipoExame;
    }

    public void setTipoExame(String tipoExame) {
        this.tipoExame = tipoExame;
    }

    public String getFicheiro() {
        return ficheiro;
    }

    public void setFicheiro(String ficheiro) {
        this.ficheiro = ficheiro;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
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

    public String getInstrucoes() {
        return instrucoes;
    }

    public void setInstrucoes(String instrucoes) {
        this.instrucoes = instrucoes;
    }

    public String getJustificacao() {
        return justificacao;
    }

    public void setJustificacao(String justificacao) {
        this.justificacao = justificacao;
    }

    public String getIdExame() {
        return idExame;
    }

    public void setIdExame(String idExame) {
        this.idExame = idExame;
    }

    @Override
    public String toString() {
        return "Exame{" +
                ", tipoExame='" + tipoExame + '\'' +
                ", ficheiro='" + ficheiro + '\'' +
                ", idPaciente='" + idPaciente + '\'' +
                ", idMedico='" + idMedico + '\'' +
                ", idConsulta='" + idConsulta + '\'' +
                ", instrucoes='" + instrucoes + '\'' +
                ", justificacao='" + justificacao + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
