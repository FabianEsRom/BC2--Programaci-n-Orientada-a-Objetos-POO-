package Ejercicio17;

public class SuscripcionPorUso extends Suscripcion {
    private double gigasConsumidos;
    private double precioPorGiga;

    public SuscripcionPorUso(String nombreUsuario, double gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        if (gigasConsumidos < 0 || precioPorGiga < 0) throw new IllegalArgumentException("Valores no negativos");
        this.gigasConsumidos = gigasConsumidos;
        this.precioPorGiga = precioPorGiga;
    }

    @Override
    public double calcularCuotaMensual() {
        return gigasConsumidos * precioPorGiga;
    }
}
