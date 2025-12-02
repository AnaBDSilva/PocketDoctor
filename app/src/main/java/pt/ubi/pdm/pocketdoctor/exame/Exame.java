package pt.ubi.pdm.pocketdoctor.exame;

import android.icu.text.SimpleDateFormat;

import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;

public class Exame {
    // Atributos
    private int idExame;
    private Date data;
    private String informacoes;
    private String tipoExame;
    private String ficheiro; // caminho para a foto/ficheiro
    private String idPaciente;
    private String idMedico;
    private String idConsulta;  // obrigatório
    private String estado; // 0 - pendente, 1 - concluído

    // Construtor vazio
    public Exame() {
    }

    // Construtor completo
    public Exame(int idExame, Date data, String informacoes, String tipoExame,
                 String ficheiro, String idPaciente, String idMedico, String estado) {
        this.idExame = idExame;
        this.data = data;
        this.informacoes = informacoes;
        this.tipoExame = tipoExame;
        this.ficheiro = ficheiro;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.estado = estado;
    }

    // Getters e Setters
    public int getIdExame() {
        return idExame;
    }

    public void setIdExame(int idExame) {
        this.idExame = idExame;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getInformacoes() {
        return informacoes;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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

    public String getDataFormatada() {
        if (data == null) return "Sem data";
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.format(data);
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
