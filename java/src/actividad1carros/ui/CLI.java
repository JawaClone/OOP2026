package actividad1carros.ui;

import java.util.Scanner;

/**
 * en ClI.java se hizo lo que es el menú principal donde te da la bienvenida
 * y tambien te da la opción de ver catalogos de carros y salir del código.
 */
public class CLI {
    private Scanner scanner;
    private int opcion;
    private String nombre;

    public CLI(Scanner scanner) {
        this.scanner = scanner;
    }

    public String mostrarMenuYObtenerNombre() {
        System.out.print("Ingresa tu nombre: ");
        this.nombre = scanner.nextLine();
        System.out.println("¡Bienvenido a BYD, " + this.nombre + "!");
        System.out.println("1 - Ver catálogo de carros");
        System.out.println("2 - Salir");
        System.out.print("Elige una opción: ");
        this.opcion = scanner.nextInt();
        scanner.nextLine();  // Limpia buffer
        return this.nombre;
    }

    public int getOpcion() {
        return this.opcion;
    }
}
