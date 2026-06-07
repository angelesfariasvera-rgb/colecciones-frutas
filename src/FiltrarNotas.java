import java.util.ArrayList;
import java.util.List;

public class FiltrarNotas {
    public static void main(String[] args) {

        // ---- PASOS 1 y 2: Crear la lista y agregar notas ----
        ArrayList<Double> notas = new ArrayList<>();
        notas.add(3.5);
        notas.add(5.8);
        notas.add(2.0);
        notas.add(6.5);
        notas.add(4.0);
        notas.add(4.7);
        notas.add(1.2);

        System.out.println("Todas las notas cargadas: " + notas);

        // ---- PASO 3: Stream para mostrar únicamente las aprobadas (>= 4.0) ----
        System.out.println("\n--- Notas Aprobadas ---");
        notas.stream() // Abrimos el flujo
                .filter(nota -> nota >= 4.0) // Filtramos: solo pasan las mayores o iguales a 4.0
                .forEach(nota -> System.out.println("- " + nota)); // Mostramos cada una en la consola


        // ---- PASO 4: Contar cuqntas notas aprobadas existen ----
        // Cada vez que queremos procesar, tenemos que abrir un stream nuevo
        long cantidadAprobados = notas.stream()
                .filter(nota -> nota >= 4.0)
                .count(); // Al final, contamos cuántas pasaron la prueba

        System.out.println("\nCantidad de notas aprobadas: " + cantidadAprobados);
    }
}