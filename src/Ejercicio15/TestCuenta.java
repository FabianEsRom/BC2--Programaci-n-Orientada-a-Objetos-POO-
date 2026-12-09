package Ejercicio15;

public class TestCuenta {
    public static void main(String[] args) {
        // 1. CuentaAhorros
        CuentaAhorros ca = new CuentaAhorros("ES01", 1000, "Laura", 3);
        ca.aplicarInteres();
        ca.mostrarInformacion(); // 1030.0

        // 2. CuentaCorriente
        CuentaCorriente cc = new CuentaCorriente("ES02", 1000, "Carlos", 500);
        cc.retirar(1200);
        cc.mostrarInformacion(); // -200.0

        try {
            cc.retirar(400); // Llegaría a -600, debe fallar
        } catch (IllegalArgumentException e) {
            System.out.println("Retiro rechazado: " + e.getMessage());
        }

        // 3. Cuenta normal
        Cuenta c = new Cuenta("ES03", 100, "Pedro");
        try {
            c.retirar(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción en cuenta normal: " + e.getMessage());
        }
    }
}
