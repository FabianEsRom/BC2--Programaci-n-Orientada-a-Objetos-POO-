package Ejercicio22;

import java.util.Scanner;

public class EjemploExcepciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PARTE A
        int numero = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print("Introduce un número entero: ");
                numero = Integer.parseInt(sc.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: eso no es un entero.");
            } finally {
                System.out.println("Fin de la lectura");
            }
        }
        System.out.println("Número leído: " + numero);
        // Si hay dos errores antes de acertar, finally se ejecuta 3 veces (una por cada intento en el bucle).

        // PARTE B
        int[] array = {10, 20, 30, 40, 50};
        try {
            System.out.print("Introduce un índice (0-4): ");
            int indice = Integer.parseInt(sc.nextLine());
            System.out.println("Valor en el array: " + array[indice]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("El dato no es válido (formato incorrecto o fuera de límites).");
        }

        // PARTE C
        try {
            int x = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Capturada específica.");
        } catch (Exception e) {
            System.out.println("Capturada general.");
        }
        /*
         * Si ponemos catch(Exception e) ANTES que catch(NumberFormatException e):
         * ERROR DE COMPILACIÓN: "exception NumberFormatException has already been caught".
         * EXPLICACIÓN: Exception es la clase padre de NumberFormatException. Si va primero,
         * atraparía todas las excepciones y el bloque específico de abajo nunca podría ejecutarse.
         */
    }
}
