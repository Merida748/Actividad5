import java.util.Comparator;

public class ComparadorPorDistancia implements Comparator<CuerpoCeleste> {

    @Override
    public int compare(CuerpoCeleste a, CuerpoCeleste b) {
        return Double.compare(a.getDistancia(), b.getDistancia());
    }
}