package Ejercicio21;

public class Ciclista extends Deportista implements Exportable {
    private double kilometros;

    public Ciclista(String nombre, double kilometros) {
        super(nombre);
        if (kilometros < 0) throw new IllegalArgumentException("Kilómetros no negativos");
        this.kilometros = kilometros;
    }

    @Override
    public double calcularPuntuacion() {
        return kilometros / 10.0;
    }

    @Override
    public String exportar() {
        return nombre + ";" + calcularPuntuacion();
    }
}
