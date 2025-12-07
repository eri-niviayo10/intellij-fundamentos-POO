package ReservasCine;

public class Main {
    public static void main(String[] args) {


        // Película con solo 3 entradas disponibles
        Pelicula theMatrix = new Pelicula("The Matrix", "Ciencia Ficción", 136, 3);

        // Sala con capacidad 20, ya con 18 ocupados (solo quedan 2 asientos)
        Sala sala2D = new Sala("B5", "2D", 20, 18);

        // Mostrar estado inicial
        System.out.println("--- ESTADO INICIAL ---");
        theMatrix.mostrarFicha();
        sala2D.mostrarEstado();

        // 2. Crear varias reservas y procesarlas.
        System.out.println("\n--- PROCESO DE RESERVAS ---");

        // Reservas exitosas
        Reserva r1 = new Reserva(theMatrix, sala2D, "Nath");
        r1.realizarReserva(); // 1ª Reserva: Éxito

        Reserva r2 = new Reserva(theMatrix, sala2D, "Ana");
        r2.realizarReserva(); // 2ª Reserva: Éxito (Sala queda llena)

        Reserva r3 = new Reserva(theMatrix, sala2D, "Margareth");
        r3.realizarReserva(); // 3ª Reserva: Éxito (Película queda sin entradas)

        // Reserva fallida (No quedan entradas/asientos)
        Reserva r4 = new Reserva(theMatrix, sala2D, "Eri");
        r4.realizarReserva(); // 4ª Reserva: FALLO


        // 3. Mostrar resultados.
        System.out.println("\n--- RESULTADOS FINALES ---");

        // Ficha actualizada de la película
        theMatrix.mostrarFicha();

        // Estado actualizado de la sala
        sala2D.mostrarEstado();

        // Detalles de cada reserva
        r1.mostrarDetalle();
        r2.mostrarDetalle();
        r3.mostrarDetalle();
        r4.mostrarDetalle();
    }
}
