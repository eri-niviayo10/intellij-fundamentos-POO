package Cafeteria;
import java.util.ArrayList;
public class Cafeteria {

        // Lo que debe modelar: nombre y una lista de pedidos.
        String nombre;
        ArrayList<Pedido> pedidos; // Una lista de objetos de tipo Pedido

        public Cafeteria(String nombre) {
            this.nombre = nombre;
            // Inicializa la lista para que pueda empezar a guardar objetos
            this.pedidos = new ArrayList<>();
        }

// Metodo para agregar un nuevo pedido a la lista.

        public void agregarPedido(Pedido p) {
            pedidos.add(p);
            System.out.println("Pedido #" + p.idPedido + " agregado a la cafetería " + nombre + ".");
        }

         // metodo para mostrar todos los pedidos registrados en la cafetería.
        public void mostrarPedidos() {
            System.out.println("\n===== Pedidos Registrados en " + nombre + " =====");
            if (pedidos.isEmpty()) {
                System.out.println("No hay pedidos registrados.");
            } else {
                for (Pedido p : pedidos) {
                    p.mostrarDetalle(); // Llama al método de cada objeto Pedido
                }
            }
            System.out.println("=====================================");
        }

         // metodo para calcular y mostrar las ventas totales, solo de pedidos entregados.
        public void mostrarVentasTotales() {
            double ventasTotales = 0.0;
            int pedidosEntregados = 0;

            // Recorre la lista de pedidos
            for (Pedido p : pedidos) {
                // Verifica si el pedido ha sido entregado
                if (p.estaEntregado()) {
                    ventasTotales += p.calcularTotal(); // Acumula el total
                    pedidosEntregados++;
                }
            }

            System.out.println("\n--- Resumen de Ventas de " + nombre + " ---");
            System.out.println("Total de Pedidos Registrados: " + pedidos.size());
            System.out.println("Pedidos Entregados: " + pedidosEntregados);
            System.out.println("VENTAS NETAS TOTALES: $" + String.format("%.2f", ventasTotales)); // Formateo simple
            System.out.println("-------------------------------------");
        }
}
