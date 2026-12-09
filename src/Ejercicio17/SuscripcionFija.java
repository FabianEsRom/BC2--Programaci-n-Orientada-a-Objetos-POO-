package Ejercicio17;

public class SuscripcionFija extends Suscripcion {
    private double cuotaMensual;

    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        if (cuotaMensual < 0) throw new IllegalArgumentException("Cuota no negativa");
        this.cuotaMensual = cuotaMensual;
    }

    @Override
    public double calcularCuotaMensual() {
        return cuotaMensual;
    }
}
