package Ejercicio18;

public interface Volador {
    int ALTURA_MAXIMA_METROS = 12000;

    void volar();

    default void aterrizar() {
        System.out.println("Aterrizando de forma estándar.");
    }

    default void despegar() {
        anunciar("Iniciando despegue...");
    }

    private void anunciar(String mensaje) {
        System.out.println("[AVISO DE VUELO] " + mensaje);
    }

    static String descripcion() {
        return "Interfaz para objetos o seres capaces de desplazarse por el aire.";
    }
}
