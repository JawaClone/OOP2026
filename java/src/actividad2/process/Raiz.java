package actividad2.process;

public class Raiz {
    /** busca raiz elevando numeros hasta encontrar el correcto */
    public static int realizarOperacion(int op1, int op2) {
        int i = 1;
        while (true) {
            int potencia = Potencia.realizarOperacion(i, op1);
            if (potencia == op2) {
                return i;
            } else if (potencia > op2) {
                return i - 1;
            }
            i++;
        }
    }
}
