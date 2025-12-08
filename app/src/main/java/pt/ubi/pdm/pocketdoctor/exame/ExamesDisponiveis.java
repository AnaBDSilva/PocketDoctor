package pt.ubi.pdm.pocketdoctor.exame;

import java.util.List;

public class ExamesDisponiveis {

    private String nomeTipo;
    private List<String> exames;

    public ExamesDisponiveis() {
    }

    public ExamesDisponiveis(String nomeTipo, List<String> exames) {
        this.nomeTipo = nomeTipo;
        this.exames = exames;
    }

    public String getNomeTipo() {
        return nomeTipo;
    }

    public void setNomeTipo(String nomeTipo) {
        this.nomeTipo = nomeTipo;
    }

    public List<String> getExames() {
        return exames;
    }

    public void setExames(List<String> exames) {
        this.exames = exames;
    }

    @Override
    public String toString() {
        return "ExamesDisponiveis{" +
                "nomeTipo='" + nomeTipo + '\'' +
                ", examesLista=" + exames +
                '}';
    }
}