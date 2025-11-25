package pt.ubi.pdm.pocketdoctor.hospital;

public class Hospital {

    public String id;
    public String nome;
    public String distrito;
    public String cidade;
    public String morada;
    public String codigo_postal;
    public boolean urgencias;
    public boolean privado;
    public String telefone;
    private double lng;
    private double lat;
    private double distanciaKm; // distância até ao utilizador

    // Construtor vazio (OBRIGATÓRIO para Firestore)
    public Hospital() {}

    // Construtor correto (7 parâmetros)
    public Hospital(String id, String nome, String distrito, String cidade,
                    String morada, String codigo_postal, boolean urgencias, boolean privado, String telefone) {

        this.id = id;
        this.nome = nome;
        this.distrito = distrito;
        this.cidade = cidade;
        this.morada = morada;
        this.codigo_postal = codigo_postal;
        this.urgencias = urgencias;
        this.privado = privado;
        this.telefone = telefone;
    }

    public Hospital(String id, String nome, String distrito, String cidade,
                    String morada, String codigo_postal, boolean urgencias, boolean privado, String telefone,
                    double lat, double lng) {

        this.id = id;
        this.nome = nome;
        this.distrito = distrito;
        this.cidade = cidade;
        this.morada = morada;
        this.codigo_postal = codigo_postal;
        this.urgencias = urgencias;
        this.privado = privado;
        this.telefone = telefone;
        this.lat = lat;
        this.lng = lng;
    }

    public Hospital(String id, String nome, String distrito, String cidade, String morada, String codigo_postal, boolean urgencias, boolean privado, String telefone, double lng, double lat, double distanciaKm) {
        this.id = id;
        this.nome = nome;
        this.distrito = distrito;
        this.cidade = cidade;
        this.morada = morada;
        this.codigo_postal = codigo_postal;
        this.urgencias = urgencias;
        this.privado = privado;
        this.telefone = telefone;
        this.lng = lng;
        this.lat = lat;
        this.distanciaKm = distanciaKm;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getMorada() {
        return morada;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }

    public String getCodigo_postal() {
        return codigo_postal;
    }

    public void setCodigo_postal(String codigo_postal) {
        this.codigo_postal = codigo_postal;
    }

    public boolean isUrgencias() {
        return urgencias;
    }

    public void setUrgencias(boolean urgencias) {
        this.urgencias = urgencias;
    }

    public boolean isPrivado() {
        return privado;
    }

    public void setPrivado(boolean privado) {
        this.privado = privado;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public double getLat() {
        return lat;
    }

    public double getLng() {
        return lng;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    @Override
    public String toString() {
        return "Hospital{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", distrito='" + distrito + '\'' +
                ", cidade='" + cidade + '\'' +
                ", morada='" + morada + '\'' +
                ", codigo_postal='" + codigo_postal + '\'' +
                ", urgencias=" + urgencias +
                ", privado=" + privado +
                ", telefone='" + telefone + '\'' +
                ", lng=" + lng +
                ", lat=" + lat +
                ", distanciaKm=" + distanciaKm +
                '}';
    }
}

