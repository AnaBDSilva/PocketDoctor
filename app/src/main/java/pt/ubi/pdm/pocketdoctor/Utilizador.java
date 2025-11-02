package pt.ubi.pdm.pocketdoctor;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Utilizador {
    private static int currentId = 0;
    protected int idUtilizador;
    protected String numTelemovel;
    protected String morada;
    protected int idade;
    protected String numEmergencia;

    public Utilizador () {
        currentId++;
        idUtilizador = currentId;
        numTelemovel = "";
        numEmergencia = "";
        morada = "";
        idade= 0;
    }

    public Utilizador(String numTelemovel, String numEmergencia, String morada, int idade) {
        currentId++;
        idUtilizador = currentId;
        this.numTelemovel = "+315" + numTelemovel;
        this.numEmergencia = "+315" + numEmergencia;
        this.morada = morada;
        this.idade = idade;

    }

    public int getIdUtilizador() {return idUtilizador;}

    public void setIdUtilizador(int idUtilizador) {this.idUtilizador = idUtilizador;}

    public String getNumTelemovel() {return numTelemovel;}

    public void setNumTelemovel(String numTelemovel) {this.numTelemovel = numTelemovel;}

    public String getMorada() {return morada;}

    public void setMorada(String morada) {this.morada = morada;}

    public int getIdade() {return idade;}

    public void setIdade(int idade) {this.idade = idade;}

    public String getNumEmergencia() {return numEmergencia;}

    public void setNumEmergencia(String numEmergencia) {this.numEmergencia = numEmergencia;}


    @Override
    public String toString() {
        return
                "idUtilizador=" + idUtilizador +
                ", numTelemovel='" + numTelemovel +
                ", morada='" + morada +
                ", idade=" + idade +
                ", numEmergencia='" + numEmergencia
                ;
    }

    
}
