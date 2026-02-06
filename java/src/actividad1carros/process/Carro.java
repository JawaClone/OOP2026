package actividad1carros.process;
import actividad1carros.data.Ticket;
/**
 * En carro.java, se agrega la descripción de los modelos de los carros de Byd, aparte se crea la opcion de cuando
 * no seleccionas ningun vehiculo te aparece un mensaje diciendo que no seleccionaste ningun vehiculo, la funcion
 * de map es crear un catálogo dinamico donde cada vehiculo es un registro con los campos como modelo/tipo/aceleracion
 * velocidad etc.
 */
import java.util.*;

public class Carro {
    private List<Map<String, Object>> carrosGenerados = new ArrayList<>();
    private List<Map<String, Object>> carrosSeleccionados = new ArrayList<>();

    public void inicializarCatalogo() {
        agregarCarros("BydSealion7", "SUV", "0-100 en 4.5 s", "215 km/h", 20.0, "Gris/Blanco/Negro/Azul", 949800.0, 1);
        agregarCarros("BydDolphinMini", "Hatchback", "0-100 en 15 s", "130 km/h", 16.0, "Verde/Blanco/Negro/Azul", 399800.0, 2);
        agregarCarros("BydYuanPro", "SUV", "0-100 en 7.9 s", "160 km/h", 17.0, "Verde/Blanco/Gris/Azul", 579800.0, 3);
        agregarCarros("BydSealf", "Sédán deportivo", "0-100 en 3.8 s", "190 km/h", 20.0, "Verde/Blanco/Gris/Azul/Negro/Rosa", 778800.0, 4);
    }

    private void agregarCarros(String modelo, String tipo, String aceleracion, String velocidad, double rines, String colores, double precio, int opcion) {
        Map<String, Object> carro = new HashMap<>();
        carro.put("modelo", modelo); carro.put("tipo", tipo); carro.put("aceleracion", aceleracion);
        carro.put("velocidad", velocidad); carro.put("rines", rines); carro.put("colores", colores);
        carro.put("precio", precio); carro.put("opcion", opcion);
        this.carrosGenerados.add(carro);
    }

    public void verCatalogo(Scanner scanner, String nombreCliente) {
        mostrarCatalogo();
        seleccionarCarros(scanner);
        if (!carrosSeleccionados.isEmpty()) {
            Ticket ticket = new Ticket(nombreCliente);
            ticket.generarTicket(carrosSeleccionados);
        } else {
            System.out.println("No seleccionaste vehículos.");
        }
    }

    private void mostrarCatalogo() {
        for (int i = 0; i < carrosGenerados.size(); i++) {
            Map<String, Object> c = carrosGenerados.get(i);
            System.out.println("\n=== Opción " + (i+1) + ": " + c.get("modelo") + " ===");
            System.out.println("Tipo: " + c.get("tipo") + " | Aceleración: " + c.get("aceleracion"));
            System.out.println("Vel. máx: " + c.get("velocidad") + " | Rines: " + c.get("rines") + "\"");
            System.out.println("Colores: " + c.get("colores") + " | Precio: $" + String.format("%.2f", (Double) c.get("precio")));
        }
    }

    private void seleccionarCarros(Scanner scanner) {
        int seleccion;
        do {
            System.out.print("\nSelecciona vehículo (1-4) o 0 para ticket: ");
            seleccion = scanner.nextInt();
            if (seleccion > 0 && seleccion <= carrosGenerados.size()) {
                carrosSeleccionados.add(carrosGenerados.get(seleccion - 1));
                System.out.println("✓ " + carrosGenerados.get(seleccion - 1).get("modelo") + " agregado.");
            }
        } while (seleccion != 0);
    }
}
