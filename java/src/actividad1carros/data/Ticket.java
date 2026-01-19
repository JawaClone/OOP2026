package actividad1carros.data;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * En este apartado de ticket.java se ve lo que es la estructura del ticket que se genera despues
 * de seleccionar los carros, aparte se hace la suma del precio de los carros y tambien se establece la fecha/hora
 * y nombre del usuario que recien metio su información.
 */
public class Ticket {
    private String nombreCliente;
    private String fechaTransaccion;

    public Ticket(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        this.fechaTransaccion = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public void generarTicket(List<Map<String, Object>> carros) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           TICKET DE VENTA - BYD");
        System.out.println("=".repeat(40));
        System.out.println("Cliente: " + this.nombreCliente);
        System.out.println("Fecha/Hora: " + this.fechaTransaccion + " CST");
        System.out.println("\nVehículos:");
        double total = 0.0;
        for (Map<String, Object> carro : carros) {
            double precio = (Double) carro.get("precio");
            System.out.printf("• %-15s $%,.2f MXN%n", carro.get("modelo"), precio);
            total += precio;
        }
        System.out.println("-".repeat(40));
        System.out.printf("TOTAL A PAGAR: $%,.2f MXN%n", total);
        System.out.println("=".repeat(40));
        System.out.println("¡Gracias por tu compra en BYD!");
    }
}
