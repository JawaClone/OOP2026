package actividad2.process;

/**
 * se implemento la operacion, se cambio de igual manera el metodo ahora es calcular, sin static,
 * uso de resta.calcular en vez de metodo estatico y la validacion de divisior 0
 */
public class Modulo implements Operacion {

    private final Resta resta = new Resta();

    @Override
    public int calcular(int op1, int op2) {
        if (op2 == 0) {
            throw new ArithmeticException("No se puede dividir entre 0");
        }
        int residuo = op1;
        while (residuo >= op2) {
            residuo = resta.calcular(residuo, op2);
        }
        return residuo;
    }
}
