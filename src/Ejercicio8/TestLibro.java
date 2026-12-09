package Ejercicio8;

public class TestLibro {
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote", "Cervantes", 1605);
        Libro libro2 = new Libro("El Quijote", "Cervantes", 1605);

        // == compara si apuntan a la misma dirección de memoria (false, son dos objetos distintos)
        System.out.println("libro1 == libro2: " + (libro1 == libro2));

        // equals() compara el contenido según lo definimos (true, tienen los mismos datos)
        System.out.println("libro1.equals(libro2): " + libro1.equals(libro2));

        System.out.println("equals(null): " + libro1.equals(null));
        System.out.println("equals(String): " + libro1.equals("El Quijote"));
        System.out.println("libro1.equals(libro1): " + libro1.equals(libro1));

        /*
         * UTILIDAD DE hashCode(): Devuelve un entero que representa al objeto. Colecciones como
         * HashSet o HashMap lo usan para ubicar objetos rápidamente. Si dos objetos son iguales
         * según equals(), DEBEN tener el mismo hashCode().
         */
    }
}