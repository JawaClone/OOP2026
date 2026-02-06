package actividad2.process;

/**
 * implementacion de operacion, se cambio el metodo a calcular, sin static de igual manera y uso de instancia
 * multiplicacion.calcular en vez de metodo estatico
 */
public class Potencia implements Operacion {

    private final multiplicacion multiplicacion = new multiplicacion();

    @Override
    public int calcular(int base, int exponente) {
        if (exponente == 0) {
            return 1;
        }
        int resultado = 1;
        for (int i = 0; i < exponente; i++) {
            resultado = multiplicacion.calcular(resultado, base);
        }
        return resultado;
    }
}
