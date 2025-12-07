package ReservasCine;

public class Reserva {
    // Atributos (Composición de objetos)
    Pelicula pelicula;
    Sala sala;
    String cliente;

    public Reserva(Pelicula pelicula, Sala sala, String cliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.cliente = cliente;
    }

    /**
     * Procesa la reserva: vende entrada y ocupa asiento.
     */
    public void realizarReserva() {
        boolean entradaVendida = pelicula.venderEntrada();
        boolean asientoOcupado = sala.ocuparAsiento();

        if (entradaVendida && asientoOcupado) {
            System.out.println("✅ Reserva procesada para " + cliente + ".");
            System.out.println("   Película: " + pelicula.getTitulo() + " | Sala: " + sala.getId());
        } else {
            System.out.println("❌ Reserva FALLIDA para " + cliente + ". No hay disponibilidad.");
        }
    }

    /**
     * Muestra los detalles de la reserva.
     */
    public void mostrarDetalle() {
        System.out.println("--- Detalle de Reserva ---");
        System.out.println("Cliente: " + cliente);
        System.out.println("Película Reservada: " + pelicula.getTitulo());
        System.out.println("Sala Asignada: " + sala.getId());
        System.out.println("--------------------------");
    }
}
