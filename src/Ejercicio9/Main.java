package Ejercicio9;

public class Main {
    public static void main(String[] args) {
        Casa casa = new Casa("Calle Mayor 1");
        Casa.Habitacion hab = casa.new Habitacion("Salón");
        hab.imprimir();

        Casa.Constructora const1 = new Casa.Constructora("Obras Sur");
        System.out.println("Constructora: " + const1.getNombre());

        /*
         * - Habitacion puede leer 'direccion' aunque sea privada porque las clases internas
         *   no estáticas tienen acceso total a los miembros de su clase contenedora y están ligadas a una instancia suya.
         * - Constructora no necesita una Casa porque al ser 'static' pertenece a la clase Casa en general,
         *   no a un objeto concreto de Casa.
         */
    }
}
