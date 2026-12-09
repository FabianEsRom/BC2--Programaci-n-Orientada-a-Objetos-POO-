package Ejercicio20;

public class InterfacesExtendidas {
    public static void main(String[] args) {
        // Parte A
        Cancion c = new Cancion();
        Reproducible r = c;
        Grabable g = c;
        Multimedia m = c;

        r.reproducir(); // Solo puede llamar a reproducir() porque el tipo de variable es Reproducible.
        g.grabar();     // Solo puede llamar a grabar() porque el tipo de variable es Grabable.
        m.reproducir(); // Puede llamar a ambos porque Multimedia hereda de las dos interfaces.
        m.grabar();

        // Parte B
        Telefono t = new Telefono();
        t.conectar();
    }
}
