public class Corredor implements Comparable<Corredor> {
    private String nombre;
    private double tiempoSegundos;


    private static int casoOrden = 1;

    //Constructor
    public Corredor(String nombre, double tiempoSegundos) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (tiempoSegundos <= 0) {
            throw new IllegalArgumentException("El tiempo debe ser mayor que 0.");
        }
        this.nombre = nombre;
        this.tiempoSegundos = tiempoSegundos;
    }

    //Getter y Setter
    public static void setCasoOrden(int caso) {
        if (caso < 1 || caso > 3) {
            throw new IllegalArgumentException("Error.");
        }
        casoOrden = caso;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTiempoSegundos() {
        return tiempoSegundos;
    }

    @Override
    public int compareTo(Corredor otro) {
        return switch (casoOrden) {
            // Ordenar por tiempo de menor a mayor
            case 1 -> Double.compare(this.tiempoSegundos, otro.tiempoSegundos);
            // Ordenar por tiempo de mayor a menor
            case 2 -> Double.compare(otro.tiempoSegundos, this.tiempoSegundos);
            // Ordenar alfabéticamente por nombre
            case 3 -> this.nombre.compareTo(otro.nombre);
            default -> Double.compare(this.tiempoSegundos, otro.tiempoSegundos);
        };
    }

    @Override
    public String toString() {
        return "Corredor{nombre='" + nombre + "', tiempoSegundos=" + tiempoSegundos + "}";
    }
}

