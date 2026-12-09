package Ejercicio25;

public class ConfiguracionExcepcion extends Exception {
    public ConfiguracionExcepcion(String mensaje) {
        super(mensaje);
    }

    public ConfiguracionExcepcion(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
