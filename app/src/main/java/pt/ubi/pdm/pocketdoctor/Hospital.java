package pt.ubi.pdm.pocketdoctor;

public class Hospital {

    public String id;
    public String nome;
    public String distrito;
    public String cidade;
    public String morada;
    public String codigo_postal;
    public double lat;
    public double lng;
    public boolean urgencias;
    public boolean privado;
    public String telefone;
    // Construtor vazio (OBRIGATÓRIO para Firestore)
    public Hospital() {}

    // Construtor correto (7 parâmetros)
    public Hospital(String id, String nome,String cidade,String distrito,
                    String morada, String codigo_postal,double lat, double lng, boolean urgencias, boolean privado, String telefone) {

        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.distrito = distrito;

        this.morada = morada;
        this.codigo_postal = codigo_postal;
        this.lat = lat;
        this.lng = lng;
        this.urgencias = urgencias;
        this.privado = privado;
        this.telefone = telefone;
    }
}
