package Ejercicio13;

public class Biblioteca {
    private String nombre;
    private Libro[] libros = new Libro[5];
    private int contador = 0;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public boolean agregarLibro(Libro libro) {
        if (contador < libros.length) {
            libros[contador] = libro;
            contador++;
            return true;
        }
        return false;
    }

    public void mostrarLibros() {
        System.out.println("Libros en " + nombre + ":");
        for (int i = 0; i < contador; i++) {
            System.out.println("- " + libros[i].getTitulo());
        }
    }
}
