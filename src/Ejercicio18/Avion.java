package Ejercicio18;

public class Avion implements Volador {
    @Override
    public void volar() {
        System.out.println("El avión enciende turbinas y cruza las nubes.");
    }

    @Override
    public void aterrizar() {
        System.out.println("El avión despliega el tren de aterrizaje en la pista.");
    }
}
