package pt.ubi.pdm.pocketdoctor.utilizador;

import java.util.ArrayList;

public class Paciente extends Utilizador {
    private String utente;
    private ArrayList<String> diagnosticos;
    //private ArrayList<Historico> historico; not sure o que fazer </3

    public Paciente () {
        super();
        utente = "";
        diagnosticos = new ArrayList<String>();
    }

    public Paciente (String numTelemovel, String morada, int idade, String numUtente, ArrayList<String> diagnosticos) {
        super(numTelemovel, morada, idade);
        this.utente = numUtente;
        this.diagnosticos = diagnosticos;
    }

    public Paciente(int id, String telemovel, String morada, int idade, String cidade, String codigo_postal, String data_nascimento, String distrito, String email, String nome, String sexo, String numUtente, ArrayList<String> diagnosticos) {
        super(id, telemovel, morada, idade, cidade, codigo_postal, data_nascimento, distrito, email, nome, sexo);
        this.utente = numUtente;
        this.diagnosticos = diagnosticos;
    }

    public ArrayList<String> getDiagnosticos() {
        return diagnosticos;
    }

    public void setDiagnosticos(ArrayList<String> diagnosticos) {this.diagnosticos = diagnosticos;}

    public String getUtente() {
        return utente;
    }

    public void setUtente(String utente) {
        this.utente = utente;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "utente=" + utente +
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
