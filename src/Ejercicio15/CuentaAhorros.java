package Ejercicio15;

public class CuentaAhorros extends Cuenta {
    private double interes;

    public CuentaAhorros(String numeroCuenta, double saldo, String titular, double interes) {
        super(numeroCuenta, saldo, titular);
        this.interes = interes;
    }

    public void aplicarInteres() {
        saldo += saldo * interes / 100;
    }

    @Override
    public void mostrarInformacion() {
        System.out.print("[Ahorros " + interes + "%] ");
        super.mostrarInformacion();
    }
}
