package actividad2.process;

/**
 * se implemento operacion
 * se cambio el metodo, ahora es calcular
 * ya no es static
 * Se dejó de usar Resta.realizarOperacion estático y ahora se usa new Resta().calcular(...) y
 * Se agregó validación de división entre 0 con excepción
 */
public class Division implements Operacion {

    private final Resta resta = new Resta();

    @Override
    public int calcular(int op1, int op2) {
        if (op2 == 0) {
            throw new ArithmeticException("No se puede dividir entre 0");
        }

        int cociente = 0;
        int acumulado = op1;

        while (acumulado >= op2) {
            acumulado = resta.calcular(acumulado, op2);
            cociente++;
        }
        return cociente;
    }
}
