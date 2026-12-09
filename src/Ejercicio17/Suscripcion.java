package Ejercicio17;

public abstract class Suscripcion {
    protected String nombreUsuario;

    public Suscripcion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public abstract double calcularCuotaMensual();

    public void mostrarUsuario() {
        System.out.print("Usuario: " + nombreUsuario);
    }
}
