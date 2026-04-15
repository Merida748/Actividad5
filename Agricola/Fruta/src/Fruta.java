import java.util.*;

public class Fruta implements Comparable<Fruta> {

    private String nombre;
    private double extensionHectareas;
    private double costoProduccionTonelada;
    private double precioVentaTonelada;
    private List<PeriodoCosecha> periodos;

    public Fruta(String nombre, double extensionHectareas, double costo, double precio) {
        this.nombre = nombre;
        this.extensionHectareas = extensionHectareas;
        this.costoProduccionTonelada = costo;
        this.precioVentaTonelada = precio;
        this.periodos = new ArrayList<>();
    }

    public void agregarPeriodo(PeriodoCosecha p) {
        periodos.add(p);
    }

    public void eliminarPeriodo(PeriodoCosecha p) {
        periodos.remove(p);
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Fruta)) return false;
        Fruta f = (Fruta) obj;
        return nombre.equals(f.nombre);
    }

    
    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    
    @Override
    public int compareTo(Fruta otra) {
        return this.nombre.compareTo(otra.nombre);
    }

    
    public double getExtensionHectareas() { return extensionHectareas; }
    public double getCostoProduccionTonelada() { return costoProduccionTonelada; }
    public double getPrecioVentaTonelada() { return precioVentaTonelada; }
    public List<PeriodoCosecha> getPeriodos() { return periodos; }
}