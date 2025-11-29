package pt.ubi.pdm.pocketdoctor.hospital;

public class Especialidades {

    public String id;
    public String nome;
    public String iconUrl;



    public String getIconUrl() {
        return iconUrl;
    }

    public Especialidades() {}
    public Especialidades(String id, String nome, String iconUrl) {
        this.id = id;
        this.nome = nome;
        this.iconUrl = iconUrl;
    }




    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
