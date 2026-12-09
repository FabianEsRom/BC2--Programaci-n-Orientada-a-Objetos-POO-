package Ejercicio23;

public class Calculadora {
    public int calcular(int a, int b, String operacion) throws OperacionNoValidaExcepcion {
        switch (operacion) {
            case "suma": return a + b;
            case "resta": return a - b;
            case "multiplicacion": return a * b;
            case "division": return a / b; // Lanza ArithmeticException si b == 0
            default: throw new OperacionNoValidaExcepcion("Operación desconocida: " + operacion);
        }
    }
}
