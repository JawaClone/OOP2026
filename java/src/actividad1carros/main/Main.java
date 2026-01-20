package actividad1carros.main;
/**
 * En Main.java es donde se cordinan todas las clases
 */

import actividad1carros.process.Carro;
import actividad1carros.ui.CLI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CLI cli = new CLI(scanner);
        String nombreCliente = cli.mostrarMenuYObtenerNombre();

        if (cli.getOpcion() == 1) {
            Carro catalogo = new Carro();
            catalogo.inicializarCatalogo();
            catalogo.verCatalogo(scanner, nombreCliente);
        }
        scanner.close();
    }
}
