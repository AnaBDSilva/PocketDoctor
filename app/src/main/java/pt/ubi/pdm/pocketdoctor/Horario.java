package pt.ubi.pdm.pocketdoctor;

import java.util.List;
import java.util.Map;

public class Horario {

    // ex: {"segunda": ["09:00", "10:00", ...]}
    public Map<String, List<String>> dias;

    public Horario() {
        // construtor vazio obrigatório para Firestore
    }

    public Horario(Map<String, List<String>> dias) {

        this.dias = dias;
    }

    public Map<String, List<String>> getDias() {
        return dias;
    }

    public void setDias(Map<String, List<String>> dias) {
        this.dias = dias;
    }
}
