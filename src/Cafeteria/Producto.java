package Cafeteria;

public class Producto {

// Lo que se debe modelar: Nombre
    String nombre;
    double precio;
    int cantidadVendida;

// constructores que permiten crear el producto con nombre y precio

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadVendida = 0;
    }

// Este metodo es llamado por la clase pedido

    public void marcarVenta() {
        cantidadVendida++;
    }

    public double getPrecio() {
        return precio;
    }

// este metodo muestra la información producto

    public void mostrarInformacion() {
        System.out.println("--- Ficha de Producto ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Unidades Vendidas: " + cantidadVendida); // Muestra la cantidad vendida
        System.out.println("-------------------------");
    }

}
