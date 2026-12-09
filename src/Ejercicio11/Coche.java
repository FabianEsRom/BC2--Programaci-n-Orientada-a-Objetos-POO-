package Ejercicio11;

public class Coche extends Vehiculo {
    private int numeroPuertas;

    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(", Puertas: " + numeroPuertas);
    }

    /*
     * Si intentamos: public String descripcionCorta() { return ""; }
     * ERROR DE COMPILACIÓN: "descripcionCorta() in Coche cannot override descripcionCorta() in Vehiculo; overridden method is final".
     * EXPLICACIÓN: La palabra clave 'final' en un método impide que las clases hijas lo sobrescriban.
     */
}
