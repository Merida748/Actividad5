import java.util.*;

public class App {

    public static void main(String[] args) {

        CuerpoCeleste estrella = new CuerpoCeleste("EstrellaX", "Gases", 4.5, "años luz");

        Observacion o1 = new Observacion(10, "N", 20, "E", "Enero");
        Observacion o2 = new Observacion(15, "N", 25, "E", "Marzo");

        estrella.agregarObservacion(o1);
        estrella.agregarObservacion(o2);

        double desplazamiento = estrella.calcularDesplazamiento(o1, o2);

        System.out.println("Desplazamiento: " + desplazamiento);

        List<CuerpoCeleste> lista = new ArrayList<>();
        lista.add(estrella);

        Collections.sort(lista);
        Collections.sort(lista, new ComparadorPorDistancia());
    }
}