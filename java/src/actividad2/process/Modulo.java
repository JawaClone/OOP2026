package actividad2.process;

public class Modulo {
    /** saca el residuo de una division */
    public static int realizarOperacion(int op1, int op2) {
        int residuo = op1;

        while (residuo >= op2) {
            residuo = Resta.realizarOperacion(residuo, op2);
        }
        return residuo;
    }
}
