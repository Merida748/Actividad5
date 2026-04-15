import java.util.*;

public class App {

    public static void main(String[] args) {

        
        Fruta manzana = new Fruta("Manzana", 10, 500, 800);
        Fruta naranja = new Fruta("Naranja", 8, 400, 700);

        
        PeriodoCosecha p1 = new PeriodoCosecha("Primavera", 2.5);
        PeriodoCosecha p2 = new PeriodoCosecha("Verano", 3.0);
        PeriodoCosecha p3 = new PeriodoCosecha("Otoño", 2.0);

        
        manzana.agregarPeriodo(p1);
        manzana.agregarPeriodo(p2);

        naranja.agregarPeriodo(p2);
        naranja.agregarPeriodo(p3);

        
        System.out.println("Ganancias por fruta:");

        for (PeriodoCosecha p : manzana.getPeriodos()) {
            double ganancia = p.calcularGanancia(
                manzana.getExtensionHectareas(),
                manzana.getCostoProduccionTonelada(),
                manzana.getPrecioVentaTonelada()
            );
            System.out.println("Manzana - " + ganancia);
        }

        
        List<Fruta> lista = new ArrayList<>();
        lista.add(manzana);
        lista.add(naranja);

        
        Collections.sort(lista);

        System.out.println("\nOrden por nombre:");
        for (Fruta f : lista) {
            System.out.println(f);
        }

        
        Collections.sort(lista, new ComparadorPorGanancia());

        System.out.println("\nOrden por ganancia total:");
        for (Fruta f : lista) {
            System.out.println(f);
        }
    }
}