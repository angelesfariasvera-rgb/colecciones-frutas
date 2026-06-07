import java.util.ArrayList;
import java.util.Scanner;

public class ListaFrutas {

    public static void main(String[] args) {
        // REQUERIMIENTO 1: Crear la lista vacia de frutas y el Scanner para leer datos
        ArrayList<String> listaFrutas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- BIENVENIDO AL ADMINISTRADOR DE FRUTAS ---");

        // REQUERIMIENTO 2: Agregar frutas
        agregarFrutas(listaFrutas, scanner);

        // REQUERIMIENTO 3: Mostrar frutas
        mostrarFrutas(listaFrutas);

        // REQUERIMIENTO 4: Mostrar cantidad
        mostrarCantidad(listaFrutas);

        // REQUERIMIENTO 5: Reemplazar una fruta
        reemplazarFruta(listaFrutas, scanner);

        // REQUERIMIENTO 6: Eliminar una fruta
        eliminarFruta(listaFrutas, scanner);

        // REQUERIMIENTO 7: Mostrar resultado final
        System.out.println("\n--- 🏁 RESULTADO FINAL DE LA LISTA ---");
        mostrarFrutas(listaFrutas);

        scanner.close();
    }

    // ==========================================
    // METODOS (FUNCIONES)
    // ==========================================

    // 2. Funcion para agregar frutas
    public static void agregarFrutas(ArrayList<String> lista, Scanner scanner) {
        System.out.println("\n--- Agregar Frutas ---");
        System.out.print("¿Cuántas frutas deseas agregar a la lista?: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer del scanner

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa el nombre de la fruta " + (i + 1) + ": ");
            String fruta = scanner.nextLine();
            lista.add(fruta); // meter el elemento a la lista
        }
    }

    // 3. Funcion para recorrer y mostrar la lista
    public static void mostrarFrutas(ArrayList<String> lista) {
        System.out.println("\n--- Lista de Frutas Actual ---");
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
        } else {
            // Un ciclo for-each para recorrerla de forma limpia
            for (String fruta : lista) {
                System.out.println("- " + fruta);
            }
        }
    }

    // 4. Funcion para mostrar el tamanio de la lista
    public static void mostrarCantidad(ArrayList<String> lista) {
        // .size() nos da el total de elementos
        System.out.println("\nCantidad actual de frutas en la lista: " + lista.size());
    }

    // 5. Funcion para cambiar una fruta por otra
    public static void reemplazarFruta(ArrayList<String> lista, Scanner scanner) {
        System.out.println("\n--- Reemplazar una Fruta ---");
        System.out.print("¿Qué fruta deseas cambiar?: ");
        String frutaVieja = scanner.nextLine();

        // Verificar si existe con .contains()
        if (lista.contains(frutaVieja)) {
            System.out.print("Ingresa el nombre de la nueva fruta: ");
            String frutaNueva = scanner.nextLine();

            // Buscamos su índice (posición) y la reemplazamos con .set()
            int indice = lista.indexOf(frutaVieja);
            lista.set(indice, frutaNueva);
            System.out.println("¡Cambio realizado con éxito! " + frutaVieja + " ➡️ " + frutaNueva);
        } else {
            System.out.println("La fruta '" + frutaVieja + "' no se encuentra en la lista.");
        }
    }

    // 6. Funcion para eliminar una fruta
    public static void eliminarFruta(ArrayList<String> lista, Scanner scanner) {
        System.out.println("\n--- Eliminar una Fruta ---");
        System.out.print("¿Qué fruta deseas eliminar?: ");
        String frutaAEliminar = scanner.nextLine();

        // Verificar si existe antes de borrar
        if (lista.contains(frutaAEliminar)) {
            lista.remove(frutaAEliminar); // saca el elemento directamente por su nombre
            System.out.println("La fruta '" + frutaAEliminar + "' ha sido eliminada.");
        } else {
            System.out.println("La fruta '" + frutaAEliminar + "' no se encuentra en la lista.");
        }
    }
}