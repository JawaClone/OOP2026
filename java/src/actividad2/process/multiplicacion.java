package actividad2.process;

public class multiplicacion{
    /** multiplica sumando el numero varias veces */

    public static int realizarOperacion(int op1, int op2) {
        int resultado = 0;
        for (int i = 0; i < op2; i++) {
            resultado = Suma.realizarOperacion(resultado, op1);
        }
        return resultado;
    }
}
