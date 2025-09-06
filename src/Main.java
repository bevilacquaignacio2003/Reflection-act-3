import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Caja<String> cajaString = new Caja<>("Hola Mundo");
        Caja<Integer> cajaInteger = new Caja<>(19);

        System.out.println("Caja<String>: " + cajaString.getContenido());
        System.out.println("Caja<Integer>: " + cajaInteger.getContenido());

        List listaSinGenericos = new ArrayList();
        listaSinGenericos.add("Programación 3");
        listaSinGenericos.add(2025);

        System.out.println("Lista sin genéricos:");
        for (Object obj : listaSinGenericos) {
            System.out.println(obj);
        }
    }
}
