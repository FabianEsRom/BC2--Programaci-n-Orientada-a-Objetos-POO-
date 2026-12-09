package Ejercicio12;

public class Empleado {
    private String nombre;
    private double salario;
    private String departamento;

    public Empleado(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getNombre() { return nombre; }
    public double getSalario() { return salario; }
    public String getDepartamento() { return departamento; }

    public void mostrarInformacion() {
        System.out.print("Nombre: " + nombre + ", Salario: " + salario + ", Dept: " + departamento);
    }
}
