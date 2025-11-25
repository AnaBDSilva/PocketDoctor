package pt.ubi.pdm.pocketdoctor.utilizador;

import java.util.ArrayList;

public class Medico extends Utilizador {

    private int numOrdem;
    private ArrayList<String> hospitais;
    private ArrayList<String> especialidades;

    public Medico (String numTelemovel, String numEmergencia, String morada, int idade, int numOrdem,
                   ArrayList<String> hospitais, ArrayList<String> especialidades) {
        super (numTelemovel, numEmergencia, morada, idade);
        this.numOrdem = numOrdem;
        this.hospitais = hospitais;
        this.especialidades = especialidades;
    }

    public Medico () {
        super();
        numOrdem = 0;
        hospitais = new ArrayList<String>();
        especialidades = new ArrayList<String>();
    }

    public int getNumOrdem() {return numOrdem;}

    public void setNumOrdem(int numOrdem) {this.numOrdem = numOrdem;}

    public ArrayList<String> getHospitais() {return hospitais;}

    public void setHospitais(ArrayList<String> hospitais) {this.hospitais = hospitais;}

    public ArrayList<String> getEspecialidades() {return especialidades;}

    public void setEspecialidades(ArrayList<String> especialidades) {this.especialidades = especialidades;}

    @Override
    public String toString() {
        return "idUtilizador=" + idUtilizador + "\n" +
                ", numTelemovel=" + numTelemovel + "\n" +
                ", morada=" + morada + "\n" +
                ", idade=" + idade + "\n" +
                ", numEmergencia=" + numEmergencia + "\n" +
                ", numOrdem= " + numOrdem + "\n" +
                hospitais.toString() + "\n" +
                especialidades.toString();
    }
}
