package actividad2.process;

/**
 * se implemento operacion, se cambio el metodo a calcular, sin static y se usa potencia.calcular en lugar de
 * potencia.realizarOperacion
 */
public class Raiz implements Operacion {

    private final Potencia potencia = new Potencia();

    @Override
    public int calcular(int grado, int numero) {
        int i = 1;
        while (true) {
            int valor = potencia.calcular(i, grado);
            if (valor == numero) {
                return i;
            }
            if (valor > numero) {
                return i - 1;
            }
            i++;
        }
    }
}
