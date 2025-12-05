package pt.ubi.pdm.pocketdoctor.consulta.classes;

public class ConsultaDetalhada {
    private final String id;
    private final String categoria;
    private final String nomeHospital;
    private final String nomeMedico;
    private final String data;
    private final String hora;

    public ConsultaDetalhada(String id, String idConsulta, String nomeHospital, String nomeMedico, String data, String hora) {
        this.id = id;
        this.categoria = idConsulta;
        this.nomeHospital = nomeHospital;
        this.nomeMedico = nomeMedico;
        this.data = data;
        this.hora = hora;
    }

    public String getId() {
        return id;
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
}