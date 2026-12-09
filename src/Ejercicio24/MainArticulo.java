package Ejercicio24;

public class MainArticulo {
    public static void main(String[] args) {
        Articulo art = new Articulo("Teclado", 25.0);

        art.actualizarPrecio(30.0); // No obliga a try-catch
        System.out.println("Precio positivo: " + art.getPrecio());

        art.actualizarPrecio(0);
        System.out.println("Precio cero: " + art.getPrecio());

        try {
            art.actualizarPrecio(-10.0);
        } catch (PrecioInvalidoException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        /*
         * PREGUNTAS TEÓRICAS:
         * 1. ¿Por qué hereda de RuntimeException? Porque pasar un precio negativo suele ser un error de
         *    lógica o programación que debe detectarse sin ensuciar todo el código con bloques try-catch.
         * 2. Diferencia con OperacionNoValidaException: Aquella era comprobada (obligaba a try-catch/throws)
         *    y esta es no comprobada (unchecked).
         * 3. ¿Cuándo conviene una comprobada? Cuando el error es externo y recuperable (ej. falta un archivo,
         *    cae la red). Las no comprobadas son para errores de programación (argumentos inválidos, nulos).
         * 4. ¿Por qué validar dentro de actualizarPrecio()? Para garantizar la encapsulación: ningún código
         *    externo podrá dejar jamás un objeto Articulo en un estado inválido.
         */
    }
}
