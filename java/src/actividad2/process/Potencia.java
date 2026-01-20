package actividad2.process;

public class Potencia {
    /** hace potencia multiplicando el numero varias veces */
    public static int realizarOperacion(int op1, int op2) {
        if (op2 == 0) return 1;

        int resultado = 1;
        for (int i = 0; i < op2; i++) {
            resultado = multiplicacion.realizarOperacion(resultado, op1);
        }
        return resultado;
    }
}
