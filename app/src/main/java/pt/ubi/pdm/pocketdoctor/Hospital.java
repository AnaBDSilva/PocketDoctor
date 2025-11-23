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
}
