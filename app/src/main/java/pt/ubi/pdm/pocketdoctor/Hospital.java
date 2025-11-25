package pt.ubi.pdm.pocketdoctor;

public class Hospital {

    private String placeId;
    private String nome;
    private String morada;
    private double lat;
    private double lng;

    private double distanciaKm; // distância até ao utilizador

    public Hospital() {
        // Firestore exige construtor vazio (para o futuro)
    }

    public Hospital(String placeId,
                    String nome,
                    String morada,
                    double lat,
                    double lng,
                    double distanciaKm) {

        this.placeId = placeId;
        this.nome = nome;
        this.morada = morada;
        this.lat = lat;
        this.lng = lng;
        this.distanciaKm = distanciaKm;
    }

    public String getPlaceId() {
        return placeId;
    }



    public String getNome() {
        return nome;
    }

    public String getMorada() {
        return morada;
    }

    public double getLat() {
        return lat;
    }

    public double getLng() {
        return lng;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }
}
