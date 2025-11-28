public class Automata {
    private int longitud;
    private int generaciones;
    private boolean[] actual;
    private boolean[] tablaVerdad;

    // Constructor
    public Automata(int longitud, int generaciones, boolean[] inicial, boolean[] tablaVerdad) {
        this.longitud = longitud;
        this.generaciones = generaciones;
        this.actual = inicial;
        this.tablaVerdad = tablaVerdad;
    }

    // Método para ejecutar el autómata
    public void ejecutar() {
        for (int g = 0; g < generaciones; g++) { // Para cada generación
            mostrarGeneracion();  // Mostramos la generación actual
            actual = siguienteGeneracion(); // Calculamos la siguiente generación
        }
    }

    // Método para mostrar la generación actual
    private void mostrarGeneracion() {
        for (int i = 0; i < actual.length; i++) { // Recorremos cada posición
            if (actual[i]) {    // Si está activa (true), mostramos '*'
                System.out.print("*");
            } else {    // Si no (false), mostramos ' '
                System.out.print(" ");
            }
        }
        System.out.println(); // Nueva línea al final
    }

    // Método para calcular la siguiente generación
    private boolean[] siguienteGeneracion() {
        boolean[] siguiente = new boolean[longitud]; // Vector para la siguiente generación
        for (int i = 0; i < longitud; i++) { // Recorremos cada posición
            // Configuración de vecinos
            boolean izquierda = false;
            boolean centro = actual[i];
            boolean derecha = false;
            // Comprobamos los vecinos
            if (i > 0) { // Si no es el primero
                izquierda = actual[i - 1];
            }
            if (i < longitud - 1) { // Si no es el último
                derecha = actual[i + 1];
            }
            int indice = calcularIndice(izquierda, centro, derecha); // Calculamos el índice en la tabla de verdad
            siguiente[i] = tablaVerdad[indice]; // Asignamos el nuevo estado según la tabla de verdad
        }
        return siguiente;
    }

    // Método para calcular el índice en la tabla de verdad
    private int calcularIndice(boolean izquierda, boolean centro, boolean derecha) {
        int valor = 0; // Valor inicial
        if (izquierda) { // Si la izquierda está activa
            valor += 4; // Suma 4 (bit de més pes, x00)
        }
        if (centro) {  // Si el centro está activo
            valor += 2; // Suma 2 (bit del mig, 0x0)
        }
        if (derecha) {  // Si la derecha está activa
            valor += 1; // Suma 1 (bit de menys pes, 00x)
        }
        return valor; 
    }
}