import java.util.*;

public class CuerpoCeleste implements Comparable<CuerpoCeleste> {

    private String nombre;
    private String composicion;
    private double distancia;
    private String unidadDistancia;
    private List<Observacion> observaciones;

    public CuerpoCeleste(String nombre, String composicion, double distancia, String unidadDistancia) {
        this.nombre = nombre;
        this.composicion = composicion;
        this.distancia = distancia;
        this.unidadDistancia = unidadDistancia;
        this.observaciones = new ArrayList<>();
    }

    public void agregarObservacion(Observacion o) {
        observaciones.add(o);
    }

    public void eliminarObservacion(Observacion o) {
        observaciones.remove(o);
    }

    public double calcularDesplazamiento(Observacion o1, Observacion o2) {
        return o1.calcularDistancia(o2);
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CuerpoCeleste)) return false;
        CuerpoCeleste c = (CuerpoCeleste) obj;
        return nombre.equals(c.nombre);
    }

    
    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    
    @Override
    public int compareTo(CuerpoCeleste otro) {
        return this.nombre.compareTo(otro.nombre);
    }

    public double getDistancia() {
        return distancia;
    }

    @Override
    public String toString() {
        return nombre;
    }
}