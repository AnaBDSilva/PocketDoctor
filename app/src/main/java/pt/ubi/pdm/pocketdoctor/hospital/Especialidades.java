package pt.ubi.pdm.pocketdoctor.hospital;

public class Especialidades {

    public String id;
    public String nome;

    public Especialidades() {}

    // Construtor correto (2 parâmetros)
    public Especialidades(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }
}
