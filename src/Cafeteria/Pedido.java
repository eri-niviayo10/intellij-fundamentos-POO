package Cafeteria;

public class Pedido {

// Atributos  de la clase pedido
    int idPedido;
    Producto producto;
    int cantidad;
    boolean entregado;

// contructor que recibe el ID el producto y la cantidad comprada

public Pedido(int idPedido, Producto producto, int cantidad) {
    this.idPedido = idPedido;
    this.producto = producto;
    this.cantidad = cantidad;
    this.entregado = false; // Un pedido siempre inicia como NO entregado
}

// metodo para calcular el total del pedido
public double calcularTotal() {
    // Pedido pide el precio al Producto y lo multiplica por la cantidad
    return producto.getPrecio() * cantidad;
}

// metodo que marca el pedido como entregado y registra la venta en el producto

    public void marcarEntregado() {
        if (!entregado) {
            this.entregado = true;

            // Registra la venta del producto tantas veces como la cantidad.
            for (int i = 0; i < cantidad; i++) {
                producto.marcarVenta(); // Llama al método del objeto Producto
            }
            System.out.println("✅ Pedido " + idPedido + " entregado. " + cantidad + " unidades de " + producto.nombre + " registradas.");
        } else {
            System.out.println("⚠️ El Pedido " + idPedido + " ya estaba marcado como entregado.");
        }
    }

    public boolean estaEntregado() {
        return entregado;
    }

// detalle completo del pedido
public void mostrarDetalle() {
    String estado = entregado ? "ENTREGADO" : "PENDIENTE";
    System.out.println("\n--- Detalle del Pedido #" + idPedido + " ---");
    System.out.println("Producto: " + producto.nombre);
    System.out.println("Cantidad: " + cantidad);
    System.out.println("Precio Unitario: $" + producto.getPrecio());
    System.out.println("TOTAL: $" + calcularTotal());
    System.out.println("Estado: " + estado);
    System.out.println("---------------------------------");
}

}
