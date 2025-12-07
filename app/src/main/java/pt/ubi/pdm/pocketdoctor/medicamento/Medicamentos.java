package pt.ubi.pdm.pocketdoctor.medicamento;

public class Medicamentos {
    private String nome;
    private String dosagem;

    public Medicamentos(String nome, String dosagem) {
        this.nome = nome;
        this.dosagem = dosagem;
    }

    public Medicamentos() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    @Override
    public String toString() {
        return "MedicamentoDisponivel{" +
                "nome='" + nome + '\'' +
                ", dosagem='" + dosagem + '\'' +
                '}';
    }
}
