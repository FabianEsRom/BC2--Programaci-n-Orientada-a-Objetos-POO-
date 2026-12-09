package Ejercicio7;

public class TestImpresora {
    public static void main(String[] args) {
        Impresora imp = new Impresora();
        imp.imprimir(10);
        imp.imprimir(5.5);
        imp.imprimir("Hola Java");
        imp.imprimir("Repetido", 3);
    }
}