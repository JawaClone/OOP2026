package actividad2.process;

public class Logaritmo {
    /** busca que exponente necesito para llegar al numero con la base */
    public static int realizarOperacion(int op1, int op2) {
        int exponente = 0;
        int valorActual = 1;

        // Multiplicamos la base por sí misma hasta alcanzar el argumento
        while (valorActual < op2) {
            valorActual = multiplicacion.realizarOperacion(valorActual, op1);
            exponente++;
        }

        // Ajuste simple: si nos pasamos, verificamos si el anterior era el exacto o retornamos aprox
        if (valorActual > op2) {
            // Lógica simple para logaritmo entero (floor)
            return exponente - 1;
        }
        return exponente;
    }
}
