package pt.ubi.pdm.pocketdoctor.consulta.classes;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ConsultaDetalhada {
    private final String id;
    private final String categoria;
    private final String nomeHospital;
    private final String nomeMedico;
    private final String data;
    private final String hora;
    private final String infoAdicional;


    public ConsultaDetalhada(String id, String idConsulta, String nomeHospital, String nomeMedico, String data, String hora) {
        this.id = id;
        this.categoria = idConsulta;
        this.nomeHospital = nomeHospital;
        this.nomeMedico = nomeMedico;
        this.data = data;
        this.hora = hora;
        this.infoAdicional = "";
    }

    public ConsultaDetalhada(String id, String idConsulta, String nomeHospital, String nomeMedico, String data, String hora, String infoAdicional) {
        this.id = id;
        this.categoria = idConsulta;
        this.nomeHospital = nomeHospital;
        this.nomeMedico = "";
        this.data = data;
        this.hora = hora;
        this.infoAdicional = infoAdicional;
    }

    public String getId() {
        return id;
    }

    public String getNomeHospital() { return nomeHospital; }
    public String getNomeMedico() { return nomeMedico; }
    public String getData() { return data; }
    public String getCategoria() {
        return categoria;
    }
    public String getHora() {
        return hora;
    }

    public String getInfoAdicional() {return infoAdicional;}

    public boolean faltaMenosDoisDiasParaConsulta() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        ZoneId systemZone = ZoneId.systemDefault();

        try {
            LocalDate consultationDate = LocalDate.parse(this.data, dateFormatter);
            Instant endInstant = consultationDate.atStartOfDay(systemZone).toInstant();
            Instant startInstant = Instant.now();

            if (endInstant.isBefore(startInstant)) {
                return true;
            }

            Duration duration = Duration.between(startInstant, endInstant);
            return duration.toHours() <= 48;
        } catch (DateTimeParseException e) {
            System.err.println("Erro ao analisar a data: " + e.getMessage());
            System.err.println("String de data problemática: " + this.data);
            return false;
        }
    }
}