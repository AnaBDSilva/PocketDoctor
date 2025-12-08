package pt.ubi.pdm.pocketdoctor.utilizador.classes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pt.ubi.pdm.pocketdoctor.Horario;

public class Medico {
    private String id;
    private String nome;
    private String especialidade;
    private String especialidadeNome;



    private List<String> hospitais;
    private String numOrdemMedico;
    private Map<String, Horario> horarios;
    private String telefone;
    private String email;



    private String passwordTemp;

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

    public void setId(String id) {
        this.id = id;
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
    /*public String getPasswordTemp() {
        return passwordTemp;
    }*/

    public void setPasswordTemp(String passwordTemp) {
        this.passwordTemp = passwordTemp;
    }

    public String getEspecialidadeNome() {
        return especialidadeNome;
    }

    public void setEspecialidadeNome(String especialidadeNome) {
        this.especialidadeNome = especialidadeNome;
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

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("nome", nome);
        map.put("numOrdem", numOrdemMedico);
        map.put("horarios", horarios);
        map.put("idEspecialidade", especialidade);
        map.put("hospitais", hospitais);
        map.put("email", email);
        map.put("telefone", telefone);
        map.put("passwordTemp", passwordTemp);
        return map;
    }




}
