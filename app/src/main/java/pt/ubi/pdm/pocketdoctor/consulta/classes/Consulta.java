package pt.ubi.pdm.pocketdoctor.consulta.classes;


import android.icu.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

//data, categoria da consulta, id medico, id paciente,
// informaçoes adicionais(notas do medico, notas do paciente)
public class Consulta {
    private String idMedico;
    private String id;
    private String idPaciente;
    private String estado;
    private String idHospital;
    private String idEspecialidade;
    private String categoria;
    private Date data;
    private String dia;
    private String hora;
    private ArrayList<String> infoAdicional;

    //construtor vazio para a base de dados conseguir criar instancias
    //dos dados
    public Consulta() {
        this.idMedico = "";
        this.id = "";
        this.idPaciente = "";
        this.idHospital = "";
        this.categoria = "";
        this.data = new Date();
        this.dia="";
        this.hora="";
        this.infoAdicional = new ArrayList<>();
        this.estado = "";
        this.idEspecialidade = "";
    }

    //TO ERASE LATER -------------------------------------------------------
    public Consulta(String idMedico, String idPaciente, String categoria, Date data, ArrayList<String> info) {
        this.id = "";
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.idHospital = "";
        this.categoria = categoria;
        this.data = data;
        this.infoAdicional = info;
        this.estado = "";
        this.idEspecialidade = "";
    }

    public Consulta(String idMedico, String idPaciente, String categoria, Date data, String idHospital, String idEspecialidade, String estado) {
        this.id = "";
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.idHospital = idHospital;
        this.categoria = categoria;
        this.data = data;
        this.infoAdicional = new ArrayList<>();
        this.estado = estado;
        this.idEspecialidade = idEspecialidade;
    }

    public Consulta(String idMedico, String idPaciente, String categoria, Date data, ArrayList<String> infoAdicional, String idHospital, String estado) {
        this.id = "";
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.categoria = categoria;
        this.data = data;
        this.dia = dia;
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

    public ArrayList<String> getInfoAdicional() {
        return infoAdicional;
    }

    public void setInfoAdicional(ArrayList<String> infoAdicional) {
        this.infoAdicional = (ArrayList<String>) infoAdicional.clone();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "idMedico=" + idMedico +
                ", idPaciente=" + idPaciente +
                ", categoria='" + categoria + '\'' +
                ", data=" + data +
                ", infoAdicional=" + infoAdicional +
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

}
