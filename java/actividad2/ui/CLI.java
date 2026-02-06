package actividad2.ui;
/**
 * se usa el tipo Operacion en lugar de llamar cada clase directamente
 * llama siempre a operacion.calcular(op1,op2) y se centraliza la eleccion
 * de operacion en obtenerOperacion
 */

import actividad2.process.*;

import java.util.Scanner;

public class CLI {

    public static void showMenu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("elige una opción");
        System.out.println("1. suma");
        System.out.println("2. resta");
        System.out.println("3. multiplicación");
        System.out.println("4. dividir");
        System.out.println("5. módulo");
        System.out.println("6. potencia");
        System.out.println("7. raíz");
        System.out.println("8. logaritmo");
        System.out.println("9. salir");

        int opcion = scanner.nextInt();
        if (opcion == 9) {
            System.out.println("Adiós");
            return;
        }

        Operacion operacion = obtenerOperacion(opcion);
        if (operacion == null) {
            System.out.println("Opción no válida");
            return;
        }

        System.out.println("Ingresa el operando 1:");
        int op1 = scanner.nextInt();
        System.out.println("Ingresa el operando 2:");
        int op2 = scanner.nextInt();

        try {
            int resultado = operacion.calcular(op1, op2);
            System.out.println("El resultado es: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error en la operación: " + e.getMessage());
        }
    }

    private static Operacion obtenerOperacion(int opcion) {
        switch (opcion) {
            case 1: return new Suma();
            case 2: return new Resta();
            case 3: return new multiplicacion();
            case 4: return new Division();
            case 5: return new Modulo();
            case 6: return new Potencia();
            case 7: return new Raiz();
            case 8: return new Logaritmo();
            default: return null;
        }
    }
}
