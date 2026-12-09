package Ejercicio11;

public class TestVehiculo {
    public static void main(String[] args) {
        Coche c = new Coche("Toyota", "Corolla", 2022, 5);
        Moto m = new Moto("Yamaha", "MT-07", 2023, 689);

        c.mostrarInformacion();
        m.mostrarInformacion();
    }
}
