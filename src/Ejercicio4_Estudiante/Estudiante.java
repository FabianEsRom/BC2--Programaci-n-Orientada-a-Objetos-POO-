package EjerciciosProgramacion.Ejercicio4_Estudiante;

public class Estudiante {
    private String nombre;
    private int edad;
    private double nota;
    private static int totalEstudiantes;

    public Estudiante(String nombre, int edad, double nota) {
        this.nombre = nombre;
        this.edad = edad;
        this.nota = nota;
        totalEstudiantes++;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre==null||nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad<=0){
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.edad = edad;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if(nota<0 || nota>10){
            throw new IllegalArgumentException("La nota debe estar entre el 0 y el 10");
        }
        this.nota = nota;
    }

    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }
    public void mostrarInformacion(){
        System.out.println(toString());
    }
    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", nota=" + nota +
                '}';
    }
}