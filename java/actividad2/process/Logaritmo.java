package actividad2.process;

/**
 * se implemento operacion, se cambio el metodo a calcular, sin static y uso de division.calcular en lugar de
 * division.realizarOperacion
 */
public class Logaritmo implements Operacion {

    private final Division division = new Division();

    @Override
    public int calcular(int base, int argumento) {
        int exponente = 0;
        int valorActual = argumento;

        while (valorActual > 1) {
            valorActual = division.calcular(valorActual, base);
            exponente++;
        }
        return exponente;
    }
}
