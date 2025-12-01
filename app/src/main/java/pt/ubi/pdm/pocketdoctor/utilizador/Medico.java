package pt.ubi.pdm.pocketdoctor.utilizador;

import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.Horario;

   
public class Medico {
    private int n_ordem_medico;
    private ArrayList<String> hospitais;
public class Medico {
    public String id;
    public String nome;
    public String especialidade;
    public List<String> hospitais;
    public String numOrdemMedico;
    public Map<String, Horario> horarios;  // ⭐ NOVO ⭐
    public String telefone;
    public String email;

    public Medico() {}


    public Medico(String id, String nome, String numOrdemMedico,
                  Map<String, Horario> horarios,
                  String especialidade, List<String> hospitais,
                  String email, String telefone) {
        this.id = id;
        this.nome = nome;
        this.numOrdemMedico = numOrdemMedico;
        this.horarios = horarios;
        this.especialidade = especialidade;
        this.hospitais = hospitais;
        this.email = email;
        this.telefone = telefone;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public List<String> getHospitais() {
        return hospitais;
    }

    public String getNumOrdemMedico() {
        return numOrdemMedico;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public Map<String, Horario> getHorarios() {
        return horarios;
    }



    @Override
    public String toString() {
        return "Medico{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", hospitais=" + hospitais +
                ", numOrdemMedico='" + numOrdemMedico + '\'' +
                ", horarios=" + horarios +
                ", telefone='" + telefone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
