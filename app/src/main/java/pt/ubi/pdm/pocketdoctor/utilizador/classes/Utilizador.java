package pt.ubi.pdm.pocketdoctor.utilizador.classes;

public class Utilizador {
    protected String telemovel;
    protected String morada;
    protected int idade;
    protected String cidade;
    protected String codigo_postal;
    protected String data_nascimento;
    protected String distrito;
    protected String email;
    protected String nome;
    protected String sexo;


    public Utilizador() {
    }

    public Utilizador(String numTelemovel, String morada, int idade) {
        this.telemovel = "+315" + numTelemovel;
        this.morada = morada;
        this.idade = idade;
    }

    public Utilizador(String telemovel, String morada, int idade, String cidade, String codigo_postal, String data_nascimento, String distrito, String email, String nome, String sexo) {
        this.telemovel = telemovel;
        this.morada = morada;
        this.idade = idade;
        this.cidade = cidade;
        this.codigo_postal = codigo_postal;
        this.data_nascimento = data_nascimento;
        this.distrito = distrito;
        this.email = email;
        this.nome = nome;
        this.sexo = sexo;
    }

    public String getTelemovel() {
        return telemovel;
    }

    public void setTelemovel(String telemovel) {
        this.telemovel = telemovel;
    }

    public String getMorada() {
        return morada;
    }

    public void setMorada(String morada) {
        this.morada = morada;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCodigo_postal() {
        return codigo_postal;
    }

    public void setCodigo_postal(String codigo_postal) {
        this.codigo_postal = codigo_postal;
    }

    public String getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(String data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Utilizador{" +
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
