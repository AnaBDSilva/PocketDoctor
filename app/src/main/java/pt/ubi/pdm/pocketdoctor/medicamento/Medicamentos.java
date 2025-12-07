package pt.ubi.pdm.pocketdoctor.medicamento;

public class Medicamentos {
    private String nome;
    private double dosagem;

    public Medicamentos(String nome, double dosagem) {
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

    public double getDosagem() {
        return dosagem;
    }

    public void setDosagem(double dosagem) {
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
