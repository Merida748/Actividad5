public class PeriodoCosecha {

    private String nombrePeriodo;
    private double cantidadToneladasPorHectarea;

    public PeriodoCosecha(String nombrePeriodo, double cantidadToneladasPorHectarea) {
        this.nombrePeriodo = nombrePeriodo;
        this.cantidadToneladasPorHectarea = cantidadToneladasPorHectarea;
    }

    public double calcularProduccionTotal(double hectareas) {
        return hectareas * cantidadToneladasPorHectarea;
    }

    public double calcularCostoTotal(double hectareas, double costoTonelada) {
        return calcularProduccionTotal(hectareas) * costoTonelada;
    }

    public double calcularGanancia(double hectareas, double costoTonelada, double precioTonelada) {
        double produccion = calcularProduccionTotal(hectareas);
        double ingreso = produccion * precioTonelada;
        double costo = produccion * costoTonelada;
        return ingreso - costo;
    }
}