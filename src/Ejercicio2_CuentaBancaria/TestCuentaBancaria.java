package EjerciciosProgramacion.Ejercicio2_CuentaBancaria;

public class TestCuentaBancaria {
    public static void main(String[] args){
        CuentaBancaria cuenta=new CuentaBancaria("Edson Fabian Espinoza Roman",450.0);

        System.out.println("=== Datos de la Cuenta Bancaria ===");
        System.out.println();
        try {
            cuenta.ingresar(250.15);
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
            System.out.println("----------------------------");
        }

        System.out.println("Titular: "+cuenta.getTitular());
        System.out.println("Saldo: "+cuenta.getSaldoInicial());
        System.out.println("--------------------------------");
        try {
            cuenta.setTitular("");
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
        try {
            cuenta.retirar(1000);
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
            System.out.println("----------------------------");
        }
        System.out.println("Titular: "+cuenta.getTitular());
        System.out.println("Saldo: "+cuenta.getSaldoInicial());
    }
}
