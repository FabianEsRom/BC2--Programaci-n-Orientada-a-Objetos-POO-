package Ejercicio20;

public class Telefono implements Wifi, Bluetooth {
    @Override
    public void conectar() {
        Wifi.super.conectar();
        System.out.println("Teléfono conectado a la red.");
    }
    /*
     * Si quitamos la sobrescritura de conectar() en Telefono:
     * ERROR DE COMPILACIÓN: "class Telefono inherits unrelated defaults for conectar() from types Wifi and Bluetooth".
     */
}
