package pt.ubi.pdm.pocketdoctor.utilizador;

import java.util.ArrayList;

public class Medico extends Utilizador {

    private int n_ordem_medico;
    private ArrayList<String> hospitais;
    private ArrayList<String> especialidades;

    public Medico (String numTelemovel, String morada, int idade, int numOrdem,
                   ArrayList<String> hospitais, ArrayList<String> especialidades) {
        super (numTelemovel, morada, idade);
        this.n_ordem_medico = numOrdem;
        this.hospitais = hospitais;
        this.especialidades = especialidades;
    }

    public Medico () {
        super();
        n_ordem_medico = 0;
        hospitais = new ArrayList<String>();
        especialidades = new ArrayList<String>();
    }

    public Medico(int id, String telemovel, String morada, int idade, String cidade, String codigo_postal, String data_nascimento, String distrito, String email, String nome, String sexo, int n_ordem_medico, ArrayList<String> hospitais, ArrayList<String> especialidades) {
        super(id, telemovel, morada, idade, cidade, codigo_postal, data_nascimento, distrito, email, nome, sexo);
        this.n_ordem_medico = n_ordem_medico;
        this.hospitais = hospitais;
        this.especialidades = especialidades;
    }

    public int getNumOrdem() {return n_ordem_medico;}

    public void setNumOrdem(int numOrdem) {this.n_ordem_medico = numOrdem;}

    public ArrayList<String> getHospitais() {return hospitais;}

    public void setHospitais(ArrayList<String> hospitais) {this.hospitais = hospitais;}

    public ArrayList<String> getEspecialidades() {return especialidades;}

    public void setEspecialidades(ArrayList<String> especialidades) {this.especialidades = especialidades;}

    @Override
    public String toString() {
        return "Medico{" +
                "n_ordem_medico=" + n_ordem_medico +
                ", hospitais=" + hospitais +
                ", especialidades=" + especialidades +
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
