import java.util.Objects;

public class Prenda implements Comparable<Prenda> {
    private String modelo;
    private String tela;
    private double costoProduccion;
    private String genero; 
    private String temporada; 

    public Prenda(String modelo, String tela, double costoProduccion, String genero, String temporada) {
        this.modelo = modelo;
        this.tela = tela;
        this.costoProduccion = costoProduccion;
        this.genero = genero;
        this.temporada = temporada;
    }

    
    public String getModelo() { return modelo; }
    public String getTela() { return tela; }
    public double getCostoProduccion() { return costoProduccion; }
    public String getGenero() { return genero; }
    public String getTemporada() { return temporada; }

    
    public double calcularPrecioVentaPieza() {
        return costoProduccion * 1.15;
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Prenda)) return false;
        Prenda p = (Prenda) obj;
        return modelo.equals(p.modelo);
    }

    
    @Override
    public int hashCode() {
        return Objects.hash(modelo);
    }

   
    @Override
    public int compareTo(Prenda otra) {
        return this.modelo.compareTo(otra.modelo);
    }
}