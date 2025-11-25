package pt.ubi.pdm.pocketdoctor;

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
                    String morada, String codigo_postal, boolean urgencias, boolean privado, String telefone,
                    double lat, double lng, double distanciaKm) {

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
    }