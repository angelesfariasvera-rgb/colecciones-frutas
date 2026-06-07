import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AgendaTelefonica {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // ---- PASO 1: Crear el HashMap ----
        // Declaramos que tanto la Llave como el Valor serán textos (String, String)
        HashMap<String, String> agenda = new HashMap<>();

        // ---- PASOS 2 y 3: Registrar 5 contactos y guardarlos ----
        System.out.println("--- Registro de 5 Contactos ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("\nContacto " + (i + 1) );
            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Teléfono: ");
            String telefono = teclado.nextLine();

            // Guardamos la pareja en el mapa usando .put()
            agenda.put(nombre, telefono);
        }

        // ---- PASO 4: Mostrar todos los contactos registrados ----
        System.out.println("\n--- Lista de Contactos Registrados ---");
        // Para recorrer un Map, le pedimos su "entrySet()" (el juego de parejas)
        for (Map.Entry<String, String> pareja : agenda.entrySet()) {
            // .getKey() nos da el nombre, .getValue() nos da el teléfono
            System.out.println("Nombre: " + pareja.getKey() + " | Teléfono: " + pareja.getValue());
        }

        // ---- PASOS 5 y 6: Solicitar un nombre y buscar su telefono ----
        System.out.println("\n--- Buscador de Contactos ---");
        System.out.print("Ingresa el nombre del contacto que deseas buscar: ");
        String nombreBuscar = teclado.nextLine();

        // Usamos .get() pasándole la llave (nombre). Si existe, nos da el telefono.
        // Si no existe en la agenda, nos devolvera "null".
        String telefonoEncontrado = agenda.get(nombreBuscar);

        if (telefonoEncontrado != null) {
            System.out.println("El teléfono de " + nombreBuscar + " es: " + telefonoEncontrado);
        } else {
            System.out.println("Lo siento, el contacto '" + nombreBuscar + "' no existe en la agenda.");
        }

        teclado.close();
    }
}