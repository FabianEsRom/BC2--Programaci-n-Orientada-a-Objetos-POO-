package Ejercicio16;

import java.util.ArrayList;

public class TestInstrumento {
    public static void presentar(Instrumento i) {
        i.tocar();
    }

    public static void main(String[] args) {
        Instrumento[] banda = {
                new Guitarra("Fender"),
                new Bateria("Pearl"),
                new Instrumento("Triángulo")
        };

        for (Instrumento inst : banda) {
            inst.tocar();
            // inst.golpearPlatillo();
            // ERROR DE COMPILACIÓN: "cannot find symbol: method golpearPlatillo()".
            // EXPLICACIÓN: El compilador mira el tipo de la referencia (Instrumento), y la clase Instrumento no tiene ese método.

            if (inst instanceof Bateria) {
                ((Bateria) inst).golpearPlatillo();
            }
        }

        System.out.println("--- ArrayList ---");
        ArrayList<Instrumento> lista = new ArrayList<>();
        lista.add(new Guitarra("Gibson"));
        lista.add(new Bateria("Tama"));
        for (Instrumento i : lista) {
            presentar(i);
        }

        // Casting incorrecto
        Instrumento guitarraOculta = new Guitarra("Ibanez");
        try {
            Bateria b = (Bateria) guitarraOculta;
        } catch (ClassCastException e) {
            System.out.println("Error de casting capturado: " + e);
        }
    }
}
