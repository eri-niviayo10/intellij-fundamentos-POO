package Cafeteria;

public class Main {
    public static void main(String[] args) {
        // 1. Crear varios productos.
        System.out.println("--- 1. Creación de Productos ---");
        Producto cafe = new Producto("Café Expresso", 2.50);
        Producto te = new Producto("Té Verde", 1.80);
        Producto pastel = new Producto("Pastel de Zanahoria", 3.99);

        // 3. Crear una cafetería.
        Cafeteria miCafeteria = new Cafeteria("Central Café");

        // 2. Crear varios pedidos con esos productos.
        System.out.println("\n--- 2. Creación de Pedidos ---");

        // Pedido 1: 3 Cafés
        Pedido p1 = new Pedido(1, cafe, 3);

        // Pedido 2: 2 Tés
        Pedido p2 = new Pedido(2, te, 2);

        // Pedido 3: 1 Pastel
        Pedido p3 = new Pedido(3, pastel, 1);

        // Pedido 4: 5 Cafés (para probar una cantidad grande)
        Pedido p4 = new Pedido(4, cafe, 5);

        // 4. Agregar los pedidos a la cafetería.
        System.out.println("\n--- 3. Agregando Pedidos a la Cafetería ---");
        miCafeteria.agregarPedido(p1);
        miCafeteria.agregarPedido(p2);
        miCafeteria.agregarPedido(p3);
        miCafeteria.agregarPedido(p4);

        // 5. Entregar algunos pedidos. (p1 y p3 serán entregados; p2 y p4 quedan PENDIENTES)
        System.out.println("\n--- 4. Procesando Entregas ---");
        p1.marcarEntregado();
        p3.marcarEntregado();

        // 6. Mostrar:

        // Los detalles de cada pedido
        System.out.println("\n\n=== 5. Mostrar Todos los Pedidos Registrados ===");
        miCafeteria.mostrarPedidos();

        // Las ventas totales de la cafetería (solo de p1 y p3)
        miCafeteria.mostrarVentasTotales();

        // Cuántas unidades se vendieron de cada producto
        System.out.println("\n\n=== 6. Mostrar el Stock de Ventas por Producto ===");
        cafe.mostrarInformacion(); // Debería mostrar 3 + 5 = 8 (si p4 fuera entregado), pero solo 3 (por p1)
        te.mostrarInformacion(); // Debería mostrar 0
        pastel.mostrarInformacion(); // Debería mostrar 1
        System.out.println("==================================================");
    }
}
