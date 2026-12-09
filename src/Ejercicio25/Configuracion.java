package Ejercicio25;

public class Configuracion {
    public static int leerPuerto(String texto) throws ConfiguracionExcepcion {
        int puerto;
        try {
            puerto = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ConfiguracionExcepcion("Puerto no válido: " + texto, e);
        }

        if (puerto < 1 || puerto > 65535) {
            throw new ConfiguracionExcepcion("Puerto fuera de rango (1-65535): " + puerto);
        }

        return puerto;
    }
}
