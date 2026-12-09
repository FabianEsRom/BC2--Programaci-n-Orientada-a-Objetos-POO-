package Ejercicio16;

public class Bateria extends Instrumento {
    public Bateria(String nombre) {
        super(nombre);
    }

    @Override
    public void tocar() {
        System.out.println("Golpeando los tambores de " + nombre);
    }

    public void golpearPlatillo() {
        System.out.println("¡Tsssh! Platillo golpeado en " + nombre);
    }
}
