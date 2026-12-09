package EjerciciosProgramacion.Ejercicio5_Profesor;

public class TestProfesor {
    private String nombre;
    private double salario;
    private String departamento;

    public TestProfesor(String nombre, double salario, String departamento) {
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario<=0){
            throw new IllegalArgumentException("El valor no puede ser menor o igual a cero");
        }
        this.salario = salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    public void mostrarInformacion(){
        System.out.println(toString());
    }
    @Override
    public String toString() {
        return "TestProfesor{" +
                "nombre='" + nombre + '\'' +
                ", salario=" + salario +
                ", departamento='" + departamento + '\'' +
                '}';
    }
}
