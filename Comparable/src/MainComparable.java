import java.util.Arrays;
public class MainComparable {
    public static void main(String[] args) {
        Corredor[] corredores = {
                new Corredor("Lucía", 54.8),
                new Corredor("Carlos", 49.2),
                new Corredor("Ana", 61.5),
                new Corredor("David", 51.0),
                new Corredor("Juan", 57.3)
        };

        //Double.compare
        Corredor.setCriterioOrden(1);
        Arrays.sort(corredores);
        System.out.println("Ordenado por tiempo (menor a mayor):");
        for (Corredor corredor : corredores) {
            System.out.println(corredor);
        }

        // Arrays.sort y Arrays.toString
        Corredor.setCriterioOrden(2);
        Arrays.sort(corredores);
        System.out.println("Ordenado por tiempo (mayor a menor):");
        for (Corredor corredor : corredores) {
            System.out.println(corredor);
        }

        //compareTo
        Corredor.setCriterioOrden(3);
        Arrays.sort(corredores);
        System.out.println("\nOrdenado alfabéticamente por nombre:");
        for (Corredor corredor : corredores) {
            System.out.println(corredor);
        }
    }
}
