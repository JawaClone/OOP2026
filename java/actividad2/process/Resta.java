package actividad2.process;
/**
 * Praticamente en todas las clases se hizo lo mismo se dejo de usar Static y realizar operacion
 * se implemento la interfaz de operacion
 * y se definio el metodo de calcular
 */
public class Resta implements Operacion {

    @Override
    public int calcular(int op1, int op2) {
        return op1 - op2;
    }
}
