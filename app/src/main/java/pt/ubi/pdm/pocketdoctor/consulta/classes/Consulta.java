package pt.ubi.pdm.pocketdoctor.consulta.classes;


import android.icu.text.SimpleDateFormat;

import com.google.firebase.firestore.DocumentId;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Locale;

public class Consulta {
    private String idMedico;
    @DocumentId
    private String id;
    private String idPaciente;
    private String estado;
    private String idHospital;
    private String idEspecialidade;
    private String categoria;
    private Date data;
    private String dataDia;
    private String hora;
    private String infoAdicional;
    private String comentariosMedico;

    public Consulta() {
        this.idMedico = "";
        this.id = "";
        this.idPaciente = "";
        this.idHospital = "";
        this.categoria = "";
        this.data = new Date();
        this.dataDia="";
        this.hora="";
        this.infoAdicional = "";
        this.estado = "";
        this.idEspecialidade = "";
        this.comentariosMedico = "";
    }

    public Consulta(String idMedico, String idPaciente, String categoria, Date data, String info) {
        this.id = "";
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.idHospital = "";
        this.categoria = categoria;
        this.data = data;
        this.infoAdicional = info;
        this.estado = "";
        this.idEspecialidade = "";
        this.comentariosMedico = "";
    }

    public Consulta(String idMedico, String idPaciente, String categoria, Date data,String diaData, String infoAdicional, String idHospital, String estado) {
        this.id = "";
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.categoria = categoria;
        this.data = data;
        this.dataDia = diaData;
        this.hora = hora;
        this.infoAdicional = infoAdicional;
        this.idHospital = idHospital;
        this.estado = estado;
        this.comentariosMedico = "";
    }

    public Consulta(String idMedico, String idPaciente, String categoria, Date data, String diaData, String infoAdicional, String idHospital, String estado, String comentariosMedico) {
        this.comentariosMedico = comentariosMedico;
        this.id = "";
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.categoria = categoria;
        this.data = data;
        this.dataDia = diaData;
        this.hora = hora;
        this.infoAdicional = infoAdicional;
        this.idHospital = idHospital;
        this.estado = estado;
    }

    public String getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(String idMedico) {
        this.idMedico = idMedico;
    }

    public String getEstado() {
        return estado;
    }

    public String getIdHospital() {
        return idHospital;
    }

    public void setIdHospital(String idHospital) {
        this.idHospital = idHospital;
    }

    public String getIdEspecialidade() {
        return idEspecialidade;
    }

    public void setIdEspecialidade(String idEspecialidade) {
        this.idEspecialidade = idEspecialidade;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    // Getter refatorado: retorna String
    public String getInfoAdicional() {
        // Garante que nunca retorna null
        return infoAdicional != null ? infoAdicional : "";
    }

    // Setter refatorado: recebe String
    public void setInfoAdicional(String infoAdicional) {
        this.infoAdicional = infoAdicional;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDataDia() {
        return dataDia;
    }

    public void setDataDia(String diaData) {
        this.dataDia = diaData;
    }

    public String getComentariosMedico() {
        return comentariosMedico;
    }

    public void setComentariosMedico(String comentariosMedico) {
        this.comentariosMedico = comentariosMedico;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "idMedico='" + idMedico + '\'' +
                ", id='" + id + '\'' +
                ", idPaciente='" + idPaciente + '\'' +
                ", estado='" + estado + '\'' +
                ", idHospital='" + idHospital + '\'' +
                ", idEspecialidade='" + idEspecialidade + '\'' +
                ", categoria='" + categoria + '\'' +
                ", data=" + data +
                ", diaData='" + dataDia + '\'' +
                ", hora='" + hora + '\'' +
                ", infoAdicional='" + infoAdicional + '\'' +
                ", comentariosMedico='" + comentariosMedico + '\'' +
                '}';
    }


    public String getDataFormatada() {
        if (this.data == null) {
            return "Data Indisponível";
        }
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        return formatter.format(this.data);
    }

    public String getDataSozinhaFormatada() {
        if (this.data == null) {
            return "Data Indisponível";
        }
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return formatter.format(this.data);
    }

    public String getHoraFormatada() {
        if (this.data == null) {
            return "Hora Indisponível";
        }
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm", Locale.getDefault());
        return formatter.format(this.data);
    }

    public boolean faltaMenosDoisDiasParaConsulta(){
        Instant startInstant = Instant.now();
        Instant endInstant = data.toInstant();
        Duration duration = Duration.between(startInstant, endInstant);

        if (Math.abs(duration.toHours()) <= 48 || endInstant.isBefore(Instant.now()))
            return true;
        else
            return false;
    }

}