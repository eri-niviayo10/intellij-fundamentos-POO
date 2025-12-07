package ReservasCine;

public class Pelicula {
    // Atributos
    String titulo;
    String genero;
    int duracionMin;
    int disponibles;

    public Pelicula(String titulo, String genero, int duracionMin, int disponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracionMin = duracionMin;
        this.disponibles = disponibles;
    }

    /**
     * Vende una entrada y disminuye la disponibilidad.
     */
    public boolean venderEntrada() {
        if (disponibles > 0) {
            disponibles--;
            return true;
        } else {
            return false;
        }
    }

    // Método Getter para el título
    public String getTitulo() {
        return titulo;
    }

    /**
     * Muestra la información completa de la película.
     */
    public void mostrarFicha() {
        System.out.println("--- Ficha de Película ---");
        System.out.println("Título: " + titulo);
        System.out.println("Género: " + genero);
        System.out.println("Duración: " + duracionMin + " min");
        System.out.println("Entradas Disponibles: " + disponibles);
        System.out.println("-------------------------");
    }
}
