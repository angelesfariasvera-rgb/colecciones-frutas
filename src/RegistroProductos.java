import java.util.ArrayList;
import java.util.Scanner;

public class RegistroProductos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // ---- PASO 1: Crear el ArrayList ----
        // Declarar la lista que solo va a guardar texto (String)
        ArrayList<String> listaProductos = new ArrayList<>();

        // ---- PASO 2: Preguntar cuantos productos registrar ----
        System.out.print("¿Cuántos productos deseas registrar?: ");
        int cantidad = teclado.nextInt();

        teclado.nextLine();

        // ---- PASO 3: Solicitar cada producto y agregarlo ----
        // Usar un bucle "for" que de vueltas segun la cantidad que nos dijeron
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa el producto " + (i + 1) + ": ");
            String producto = teclado.nextLine();

            // Usamos .add() para meter el producto a nuestra lista
            listaProductos.add(producto);
        }

        // ---- PASO 4: Mostrar todos los productos registrados ----
        System.out.println("\n--- Productos Registrados ---");
        // El bucle for each es el más facil para recorrer listas de arriba a abajo
        for (String prod : listaProductos) {
            System.out.println("- " + prod);
        }

        // ---- PASO 5: Mostrar cuantos productos fueron ingresados ----
        // Usamos .size() que nos dice cuantos elementos tiene la lista en total
        System.out.println("\nTotal de productos ingresados: " + listaProductos.size());

        // Cerramos el scanner para ser ordenados
        teclado.close();
    }
}
