package Ejercicio19;

public class Corredor implements Comparable<Corredor> {
    private String nombre;
    private double tiempoSegundos;

    public Corredor(String nombre, double tiempoSegundos) {
        this.nombre = nombre;
        this.tiempoSegundos = tiempoSegundos;
    }

    @Override
    public int compareTo(Corredor otro) {
        // 1. De menor a mayor tiempo (gana el más rápido):
        return Double.compare(this.tiempoSegundos, otro.tiempoSegundos);

        // 2. Para ordenar de mayor a menor tiempo, descomenta la siguiente línea y comenta la anterior:
        // return Double.compare(otro.tiempoSegundos, this.tiempoSegundos);

        // 3. Para ordenar alfabéticamente por nombre, descomenta la siguiente línea y comenta las anteriores:
        // return this.nombre.compareTo(otro.nombre);
    }

    @Override
    public String toString() {
        return nombre + " (" + tiempoSegundos + "s)";
    }
}
