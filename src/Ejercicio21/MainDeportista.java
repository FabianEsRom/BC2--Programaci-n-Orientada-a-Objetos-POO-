package Ejercicio21;

import java.util.Arrays;

public class MainDeportista {
    public static void main(String[] args) {
        Futbolista[] futbolistas = {
                new Futbolista("Luis", 5),
                new Futbolista("Lucía", 12),
                new Futbolista("Marcos", 8)
        };
        Arrays.sort(futbolistas);
        System.out.println(Arrays.toString(futbolistas));

        Exportable[] lista = {
                new Futbolista("Lucía", 12),
                new Ciclista("Pablo", 250.0)
        };

        for (Exportable e : lista) {
            System.out.println(e.exportar());
        }
    }
}
