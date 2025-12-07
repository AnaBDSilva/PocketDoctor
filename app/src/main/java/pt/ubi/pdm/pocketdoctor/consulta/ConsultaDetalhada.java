package pt.ubi.pdm.pocketdoctor.consulta;

public class ConsultaDetalhada {
    private final String categoria;
    private final String nomeHospital;
    private final String nomeMedico;
    private final String data;
    private final String hora;
    private final String infoAdicional;


    public ConsultaDetalhada(String idConsulta, String nomeHospital, String nomeMedico, String data, String hora) {
        this.categoria = idConsulta;
        this.nomeHospital = nomeHospital;
        this.nomeMedico = nomeMedico;
        this.data = data;
        this.hora = hora;
        this.infoAdicional = "";
    }

    public ConsultaDetalhada(String idConsulta, String nomeHospital, String nomeMedico, String data, String hora, String infoAdicional) {
        this.categoria = idConsulta;
        this.nomeHospital = nomeHospital;
        this.nomeMedico = "";
        this.data = data;
        this.hora = hora;
        this.infoAdicional = infoAdicional;
    }

    public String getNomeHospital() { return nomeHospital; }
    public String getNomeMedico() { return nomeMedico; }
    public String getData() { return data; }
    public String getCategoria() {
        return categoria;
    }
    public String getHora() {
        return hora;
    }

    public String getInfoAdicional() {return infoAdicional;}
}