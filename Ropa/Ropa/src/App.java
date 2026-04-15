import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) {

        Prenda p1 = new Prenda("Camisa01", "Algodón", 100, "masculino", "verano");
        Prenda p2 = new Prenda("Vestido01", "Seda", 200, "femenino", "primavera");

        Lote lote1 = new Lote("L001", 50, LocalDate.now(), p1);

        System.out.println("Costo del lote: " + lote1.calcularCostoLote());
        System.out.println("Monto de recuperación: " + lote1.calcularMontoRecuperacion());

        
        ArrayList<Prenda> lista = new ArrayList<>();
        lista.add(p1);
        lista.add(p2);

        Collections.sort(lista); 

        System.out.println("Orden por modelo:");
        for (Prenda p : lista) {
            System.out.println(p.getModelo());
        }

        
        Collections.sort(lista, new ComparadorPorCosto());

        System.out.println("Orden por costo:");
        for (Prenda p : lista) {
            System.out.println(p.getModelo() + " - " + p.getCostoProduccion());
        }
    }
}