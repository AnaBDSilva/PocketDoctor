package pt.ubi.pdm.pocketdoctor.utilizador;

import java.util.ArrayList;

public class Paciente extends Utilizador {
    private int numUtente;
    private ArrayList<String> diagnosticos;
    //private ArrayList<Historico> historico; not sure o que fazer </3

    public Paciente () {
        super();
        numUtente = 0;
        diagnosticos = new ArrayList<String>();
    }

    public Paciente (String numTelemovel, String morada, int idade, int numUtente, ArrayList<String> diagnosticos) {
        super(numTelemovel, morada, idade);
        this.numUtente = numUtente;
        this.diagnosticos = diagnosticos;
    }

    public Paciente(int id, String telemovel, String morada, int idade, String cidade, String codigo_postal, String data_nascimento, String distrito, String email, String nome, String sexo, int numUtente, ArrayList<String> diagnosticos) {
        super(id, telemovel, morada, idade, cidade, codigo_postal, data_nascimento, distrito, email, nome, sexo);
        this.numUtente = numUtente;
        this.diagnosticos = diagnosticos;
    }

    public int getNumUtente() {
        return numUtente;
    }

    public void setNumUtente(int numUtente) {
        this.numUtente = numUtente;
    }

    public ArrayList<String> getDiagnosticos() {
        return diagnosticos;
    }

    public void setDiagnosticos(ArrayList<String> diagnosticos) {this.diagnosticos = diagnosticos;}

    @Override
    public String toString() {
        return "Paciente{" +
                "numUtente=" + numUtente +
                ", diagnosticos=" + diagnosticos +
                ", id=" + id +
                ", telemovel='" + telemovel + '\'' +
                ", morada='" + morada + '\'' +
                ", idade=" + idade +
                ", cidade='" + cidade + '\'' +
                ", codigo_postal='" + codigo_postal + '\'' +
                ", data_nascimento='" + data_nascimento + '\'' +
                ", distrito='" + distrito + '\'' +
                ", email='" + email + '\'' +
                ", nome='" + nome + '\'' +
                ", sexo='" + sexo + '\'' +
                '}';
    }
}
