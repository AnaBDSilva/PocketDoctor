package pt.ubi.pdm.pocketdoctor;

import java.time.LocalDate;

public class Exame {
    // Atributos
    private int idExame;
    private LocalDate data;
    private String informacoes;
    private String tipoExame;
    private String ficheiro; // caminho para a foto/ficheiro
    private int idPaciente;
    private int idMedico;

    // Construtor vazio
    public Exame() {
    }

    // Construtor completo
    public Exame(int idExame, LocalDate data, String informacoes, String tipoExame,
                 String ficheiro, int idPaciente, int idMedico) {
        this.idExame = idExame;
        this.data = data;
        this.informacoes = informacoes;
        this.tipoExame = tipoExame;
        this.ficheiro = ficheiro;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
    }

    // Getters e Setters
    public int getIdExame() {
        return idExame;
    }

    public void setIdExame(int idExame) {
        this.idExame = idExame;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getInformacoes() {
        return informacoes;
    }

    public void setInformacoes(String informacoes) {
        this.informacoes = informacoes;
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

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }


    @Override
    public String toString() {
        return "Exame {" +
                "idExame=" + idExame +
                ", data=" + data +
                ", informacoes='" + informacoes + '\'' +
                ", tipoExame='" + tipoExame + '\'' +
                ", ficheiro='" + ficheiro + '\'' +
                ", idPaciente=" + idPaciente +
                ", idMedico=" + idMedico +
                '}';
    }
}
