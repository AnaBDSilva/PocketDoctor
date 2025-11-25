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

    public Paciente (String numTelemovel, String numEmergencia, String morada, int idade, int numUtente, ArrayList<String> diagnosticos) {
        super(numTelemovel, numEmergencia, morada, idade);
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
        return "idUtilizador=" + idUtilizador +
                ", numTelemovel= " + numTelemovel +
                ", morada= " + morada +
                ", idade=" + idade +
                ", numEmergencia= " + numEmergencia +
                ", numUtente= " + numUtente +
                ", diagnosticos= " + diagnosticos;

    }
}
