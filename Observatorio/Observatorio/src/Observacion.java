public class Observacion {

    private double latitud;
    private String hemisferioLat;
    private double longitud;
    private String hemisferioLon;
    private String periodo;

    public Observacion(double latitud, String hemisferioLat, double longitud, String hemisferioLon, String periodo) {
        this.latitud = latitud;
        this.hemisferioLat = hemisferioLat;
        this.longitud = longitud;
        this.hemisferioLon = hemisferioLon;
        this.periodo = periodo;
    }

    public double calcularDistancia(Observacion otra) {

        double lat1 = hemisferioLat.equalsIgnoreCase("S") ? -latitud : latitud;
        double lat2 = otra.hemisferioLat.equalsIgnoreCase("S") ? -otra.latitud : otra.latitud;

        double lon1 = hemisferioLon.equalsIgnoreCase("O") ? -longitud : longitud;
        double lon2 = otra.hemisferioLon.equalsIgnoreCase("O") ? -otra.longitud : otra.longitud;

        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        return Math.sqrt(dLat * dLat + dLon * dLon);
    }
}