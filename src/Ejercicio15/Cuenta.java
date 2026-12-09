package Ejercicio15;

public class Cuenta {
    private String numeroCuenta;
    protected double saldo;
    private String titular;

    public Cuenta(String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void ingresar(double cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser mayor que 0");
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            throw new IllegalArgumentException("Cantidad inválida o saldo insuficiente");
        }
        saldo -= cantidad;
    }

    public void mostrarInformacion() {
        System.out.println("Cuenta " + numeroCuenta + " (" + titular + ") - Saldo: " + saldo);
    }
}
