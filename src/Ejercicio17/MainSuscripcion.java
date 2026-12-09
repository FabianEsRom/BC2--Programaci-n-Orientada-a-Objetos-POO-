package Ejercicio17;

public class MainSuscripcion {
    public static void main(String[] args) {
        // Suscripcion s = new Suscripcion("x");
        // ERROR DE COMPILACIÓN: "Suscripcion is abstract; cannot be instantiated".

        Suscripcion[] suscripciones = {
                new SuscripcionFija("Marta", 19.99),
                new SuscripcionPorUso("Jorge", 15, 1.5)
        };

        double total = 0;
        for (Suscripcion s : suscripciones) {
            s.mostrarUsuario();
            double cuota = s.calcularCuotaMensual();
            System.out.println(" -> Cuota: " + cuota + "€");
            total += cuota;
        }
        System.out.println("Suma total: " + total + "€");
    }
}
