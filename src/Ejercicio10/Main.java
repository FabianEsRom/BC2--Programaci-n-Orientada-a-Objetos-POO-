package Ejercicio10;

public class Main {
    public static void main(String[] args) {
        Ordenador o1 = new Ordenador("HP", "Pavilion", 8);
        Ordenador o2 = new Ordenador("Lenovo", "ThinkPad");
        Ordenador o3 = new Ordenador();

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);

        // Monitor m = new Monitor();
        // ERROR DE COMPILACIÓN: "constructor Monitor in class Monitor cannot be applied to given types".
        // EXPLICACIÓN: Java solo crea el constructor vacío por defecto si no escribes ningún constructor.
        // Al definir Monitor(int pulgadas), el constructor sin parámetros deja de existir.
    }
}
