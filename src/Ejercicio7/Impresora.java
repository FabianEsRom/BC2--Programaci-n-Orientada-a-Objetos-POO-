package Ejercicio7;

public class Impresora {
    public void imprimir(int numero) {
        System.out.println("Entero: " + numero);
    }

    public void imprimir(double numero) {
        System.out.println("Decimal: " + numero);
    }

    public void imprimir(String texto) {
        System.out.println("Texto: " + texto);
    }

    public void imprimir(String texto, int veces) {
        for (int i = 0; i < veces; i++) {
            System.out.println(texto);
        }
    }

    /*
     * Si añadimos: public String imprimir(int numero) { return ""; }
     * ERROR DE COMPILACIÓN: "method imprimir(int) is already defined in class Impresora".
     * EXPLICACIÓN: El tipo de retorno no forma parte de la firma del método. Si llamáramos
     * a imp.imprimir(5) sin guardar el resultado en una variable, Java no sabría cuál de los dos ejecutar.
     */
}