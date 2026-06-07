import java.util.HashSet;
import java.util.Scanner;

public class RegistroUsuarios {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // ---- PASO 1: Crear el HashSet ----
        // Declaramos el Set para guardar nombres de usuario unicos
        HashSet<String> usuariosUnicos = new HashSet<>();

        // ---- PASO 2: Preguntar cuantos usuarios se desean registrar ----
        System.out.print("¿Cuántos usuarios deseas registrar?: ");
        int cantidad = teclado.nextInt();
        teclado.nextLine(); // Limpiamos el Enter

        // ---- PASOS 3, 4 y 5: Solicitar, intentar agregar y validar ----
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa el nombre de usuario " + (i + 1) + ": ");
            String usuario = teclado.nextLine();

            // Guardamos el resultado del .add() en un booleano
            boolean sePudoAgregar = usuariosUnicos.add(usuario);

            // Si devuelve false, significa que ya existia en la lista
            if (!sePudoAgregar) {
                System.out.println("Usuario repetido");
            }
        }

        // ---- PASO 6: Mostrar todos los usuarios unicos registrados ----
        System.out.println("\n--- Usuarios Únicos Registrados ---");
        // Al igual que con el ArrayList, podemos usar un for-each
        // Nota: Vas a ver que no salen necesariamente en el orden en que los escribiste
        for (String user : usuariosUnicos) {
            System.out.println("- " + user);
        }

        // ---- PASO 7: Mostrar cuantos usuarios unicos existen ----
        // También usa .size() para saber el total
        System.out.println("\nTotal de usuarios únicos: " + usuariosUnicos.size());

        teclado.close();
    }
}