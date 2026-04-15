import java.time.LocalDate;

public class Lote {
    private String numeroLote;
    private int numeroPiezas;
    private LocalDate fechaFabricacion;
    private Prenda prenda;

    public Lote(String numeroLote, int numeroPiezas, LocalDate fechaFabricacion, Prenda prenda) {
        this.numeroLote = numeroLote;
        this.numeroPiezas = numeroPiezas;
        this.fechaFabricacion = fechaFabricacion;
        this.prenda = prenda;
    }

    
    public double calcularCostoLote() {
        return numeroPiezas * prenda.getCostoProduccion();
    }

    
    public double precioVentaPorPiezaLote() {
        return prenda.getCostoProduccion() * 1.05;
    }

   
    public double calcularMontoRecuperacion() {
        return numeroPiezas * precioVentaPorPiezaLote();
    }

    
    public String getNumeroLote() { return numeroLote; }
    public int getNumeroPiezas() { return numeroPiezas; }
    public LocalDate getFechaFabricacion() { return fechaFabricacion; }
    public Prenda getPrenda() { return prenda; }
}