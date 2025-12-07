package ReservasCine;

public class Sala {
    // Atributos
    String id;
    String tipo;
    int capacidadTotal;
    int ocupados;

    public Sala(String id, String tipo, int capacidadTotal, int ocupados) {
        this.id = id;
        this.tipo = tipo;
        this.capacidadTotal = capacidadTotal;
        this.ocupados = ocupados;
    }

    /**
     * Ocupa un asiento si hay capacidad disponible.
     */
    public boolean ocuparAsiento() {
        if (ocupados < capacidadTotal) {
            ocupados++;
            return true;
        } else {
            return false;
        }
    }

    // Método Getter para el ID
    public String getId() {
        return id;
    }

    /**
     * Muestra el estado actual de la sala.
     */
    public void mostrarEstado() {
        System.out.println("--- Estado de la Sala ---");
        System.out.println("Identificador: " + id);
        System.out.println("Tipo: " + tipo);
        System.out.println("Capacidad Total: " + capacidadTotal);
        System.out.println("Asientos Ocupados: " + ocupados);
        System.out.println("Asientos Libres: " + (capacidadTotal - ocupados));
        System.out.println("-------------------------");
    }
}
