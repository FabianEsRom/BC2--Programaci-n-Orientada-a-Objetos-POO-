package Ejercicio13;

public class Main {
    public static void main(String[] args) {
        /*
         * 1. Gato y Animal: Herencia ("es un"), porque un gato es un tipo específico de animal.
         * 2. Biblioteca y Libro: Composición ("tiene un"), porque una biblioteca contiene libros.
         * 3. Gerente y Empleado: Herencia ("es un"), porque un gerente es un empleado con funciones extra.
         * 4. Bicicleta y Rueda: Composición ("tiene un"), porque una bicicleta está formada por ruedas.
         * 5. Estudiante y Asignatura: Composición/Asociación ("tiene un"), porque un estudiante cursa asignaturas, no es una asignatura.
         */

        Bicicleta bici = new Bicicleta("Orbea", new Rueda(29), new Rueda(29));
        bici.mostrar();

        Biblioteca biblio = new Biblioteca("Biblioteca Central");
        for (int i = 1; i <= 6; i++) {
            boolean añadido = biblio.agregarLibro(new Libro("Libro " + i));
            if (!añadido) {
                System.out.println("No se pudo añadir el Libro " + i + " (biblioteca llena).");
            }
        }
        biblio.mostrarLibros();
    }
}
