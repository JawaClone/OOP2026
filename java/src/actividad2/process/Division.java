package actividad2.process;

public class Division {
    /** divide restando el divisor varias veces */
    public static int realizarOperacion(int op1, int op2) {
        int cociente = 0;
        int acumulado = op1;

        // Mientras el residuo sea mayor o igual al divisor, seguimos restando
        while (acumulado >= op2) {
            acumulado = Resta.realizarOperacion(acumulado, op2);
            cociente++; // Incrementamos contador manualmente (cociente = cociente + 1)
        }
        return cociente;
    }
}
