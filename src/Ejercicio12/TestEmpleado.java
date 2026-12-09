package Ejercicio12;

public class TestEmpleado {
    public static void main(String[] args) {
        Gerente g = new Gerente("Ana", 3000, "Ventas", 500);
        Desarrollador d = new Desarrollador("Luis", 2500, "IT", "Java");

        g.mostrarInformacion();
        d.mostrarInformacion();

        /*
         * Si los atributos de Empleado fueran 'protected', Gerente podría acceder directamente
         * a la variable 'salario' (ej. return salario + bono;) sin necesidad de usar getSalario().
         */
    }
}
