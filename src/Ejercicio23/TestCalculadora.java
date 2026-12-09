package Ejercicio23;

public class TestCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        try {
            System.out.println("Suma: " + calc.calcular(10, 5, "suma"));
            System.out.println("Resta: " + calc.calcular(10, 5, "resta"));
            System.out.println("Mult: " + calc.calcular(10, 5, "multiplicacion"));
            System.out.println("Div: " + calc.calcular(10, 5, "division"));

            // Prueba operación inválida
            calc.calcular(10, 5, "potencia");
        } catch (OperacionNoValidaExcepcion e) {
            System.out.println("Error de operación: " + e.getMessage());
        }

        try {
            // Prueba división por cero
            calc.calcular(10, 0, "division");
        } catch (OperacionNoValidaExcepcion | ArithmeticException e) {
            System.out.println("Error matemático: " + e.getMessage());
        }

        /*
         * PREGUNTAS TEÓRICAS:
         * 1. ¿Por qué hereda de Exception y no de RuntimeException? Para convertirla en una excepción
         *    comprobada (checked), obligando al programador a gestionar el error de una operación mal escrita.
         * 2. ¿Por qué el compilador obliga a capturarla o declararla? Porque todas las subclases de Exception
         *    (salvo RuntimeException) están sujetas a la regla "Catch or Specify" de Java.
         * 3. ¿Por qué no hace falta declarar ArithmeticException? Porque hereda de RuntimeException (no comprobada).
         * 4. Diferencia entre throw y throws: 'throw' se usa dentro del código para lanzar una excepción concreta;
         *    'throws' se pone en la cabecera del método para avisar de que ese método puede lanzar esa excepción.
         */
    }
}
