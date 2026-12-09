package Ejercicio25;

public class MainConfiguracion {
    public static void main(String[] args) {
        String[] pruebas = {"8080", "abc", "70000"};

        for (String texto : pruebas) {
            try {
                int p = Configuracion.leerPuerto(texto);
                System.out.println("Texto '" + texto + "' -> Puerto: " + p);
            } catch (ConfiguracionExcepcion e) {
                System.out.println("Error con '" + texto + "': " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("   Causa original: " + e.getCause() + " | Tipo: " + e.getCause().getClass().getSimpleName());
                } else {
                    System.out.println("   Sin causa asociada.");
                }
            }
        }

        /*
         * PREGUNTAS TEÓRICAS:
         * 1. ¿Qué es una excepción encadenada? Es una excepción que envuelve a otra excepción anterior
         *    que provocó el fallo original.
         * 2. ¿Para qué sirve getCause()? Para recuperar la excepción original que desencadenó el problema.
         * 3. ¿Qué información perderíamos sin conservar la causa? Perderíamos la traza exacta (stack trace)
         *    y el motivo técnico real del fallo de bajo nivel (en este caso, el NumberFormatException).
         * 4. ¿Por qué ConfiguracionException es comprobada? Porque leer una configuración externa es una
         *    operación propensa a fallos del usuario o de archivos que el programa debe saber gestionar.
         */
    }
}
