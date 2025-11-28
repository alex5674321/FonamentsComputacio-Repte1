import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leemos tipo de autómata
        String tipo = sc.next();
        if (!tipo.equals("A") && !tipo.equals("B") && !tipo.equals("U")) { // Miramos que el tipo sea válido
            System.out.println("Error: el tipo debe ser A, B o U."); // Mensaje de error si no es válido
            return; // Salimos del programa
        }

        // Leemos longitud y generaciones
        if (!sc.hasNextInt()) { // Comprobamos que sea un entero
            System.out.println("Error: se esperaba un número entero para la longitud.");
            return; // Salimos del programa si no lo es
        }
        int longitud = sc.nextInt();

        if (!sc.hasNextInt()) { // Comprobamos que sea un entero
            System.out.println("Error: se esperaba un número entero para las generaciones.");
            return; // Salimos del programa si no lo es
        }
        int generaciones = sc.nextInt();

        if (longitud <= 0 || generaciones <= 0) {   // Comprobamos que sean mayores que 0
            System.out.println("Error: longitud y generaciones deben ser > 0");
            return; // Salimos del programa si no lo son
        }

        // Leemos configuración inicial
        String inici = sc.next(); // Buscamos "init_start"
        if (!inici.equals("init_start")) { // Comprobamos que sigue "init_start"
            System.out.println("Error: se esperaba 'init_start' en la entrada.");   // Mensaje de error si no lo es
            return; // Salimos del programa
        }

        // Leemos posiciones iniciales activas
        boolean[] inicial = new boolean[longitud]; // Vector para la configuración inicial
        String palabra = sc.next(); // Leemos la siguiente palabra
        while (!palabra.equals("init_end")) {   // Mientras no sea "init_end"
            try {
                // Comprobamos manualmente que no contiene punto decimal ni coma
                if (palabra.contains(".") || palabra.contains(",")) {   // Si contiene punto o coma
                    System.out.println("Error: '" + palabra + "' no es un número entero válido."); // Mensaje de error, no es entero
                    return; // Salimos del programa
                }

                int posicion = Integer.parseInt(palabra);   // Convertimos la palabra a entero

                if (posicion <= 0 || posicion > longitud) {  // Comprobamos que la posición esté dentro del rango
                    System.out.println("Error: posición " + posicion + " fuera de rango."); // Mensaje de error si no lo está
                    return; // Salimos del programa
                }

                inicial[posicion - 1] = true;   // Marcamos la posición como activa (restamos 1 para índice 0-based)
            } 
            catch (NumberFormatException e) {   // Capturamos error si no es un número válido
                System.out.println("Error: '" + palabra + "' no es un número válido."); // Mensaje de error si no es válido
                return; // Salimos del programa
            }
            palabra = sc.next();    // Leemos la siguiente palabra
        }

        // Definir la tabla de verdad según el tipo de autómata
        boolean[] tablaVerdad = new boolean[8]; // Tabla de verdad de 8 entradas (3 bits)
        if (tipo.equals("U")) { // Si es tipo U, leemos la cadena de bits (tabla de verdad "universal")
            if (!sc.hasNext()) { // Comprobamos que haya una cadena de bits
                System.out.println("Error: no se ha proporcionado la cadena de bits."); // Mensaje de error si no la hay
                return; // Salimos del programa
            }
            String cadenaBits = sc.next(); // Leemos la cadena de bits
            if (cadenaBits.length() != 8) { // Comprobamos que tenga 8 bits
                System.out.println("Error: la cadena debe tener exactamente 8 bits."); // Mensaje de error si no los tiene
                return; // Salimos del programa
            }
            for (int i = 0; i < 8; i++) { // Recorremos cada bit de la cadena
                char bit = cadenaBits.charAt(i);    // Obtenemos el bit en la posición i
                if (bit == '0') {   // Si es '0', asignamos false
                    tablaVerdad[7 - i] = false;
                } else if (bit == '1') {  // Si es '1', asignamos true
                    tablaVerdad[7 - i] = true;
                } else {    // Si no es ni '0' ni '1', mostramos error
                    System.out.println("Error: la cadena solo debe contener bits (0 o 1).");
                    return; // Salimos del programa
                }
            }
        } 
        else if (tipo.equals("A")) { // Tabla de verdad predefinida para tipo A
            tablaVerdad = new boolean[] {
                false, true, false, true, true, true, true, false
            };
        } 
        else if (tipo.equals("B")) { // Tabla de verdad predefinida para tipo B
            tablaVerdad = new boolean[] {
                false, true, true, false, true, false, true, false
            };
        }
        // Crear y ejecutar el autómata
        Automata automata = new Automata(longitud, generaciones, inicial, tablaVerdad);
        automata.ejecutar();
    }
}