import java.util.Comparator;

public class ComparadorPorGanancia implements Comparator<Fruta> {

    @Override
    public int compare(Fruta a, Fruta b) {

        double gananciaA = calcularGananciaTotal(a);
        double gananciaB = calcularGananciaTotal(b);

        return Double.compare(gananciaA, gananciaB);
    }

    private double calcularGananciaTotal(Fruta f) {
        double total = 0;

        for (PeriodoCosecha p : f.getPeriodos()) {
            total += p.calcularGanancia(
                f.getExtensionHectareas(),
                f.getCostoProduccionTonelada(),
                f.getPrecioVentaTonelada()
            );
        }

        return total;
    }
}