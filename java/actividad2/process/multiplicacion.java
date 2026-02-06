package actividad2.process;
/**
 * se implemento operacion, tambien ya no es realizar operacion, ahora es calcular y se quito static
 */
public class multiplicacion implements Operacion {

    @Override
    public int calcular(int op1, int op2) {
        int resultado = 0;
        for (int i = 0; i < op2; i++) {
            resultado = resultado + op1;
        }
        return resultado;
    }
}
