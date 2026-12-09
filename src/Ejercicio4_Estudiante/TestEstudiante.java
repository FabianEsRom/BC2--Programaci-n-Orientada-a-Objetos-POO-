package EjerciciosProgramacion.Ejercicio4_Estudiante;

public class TestEstudiante {
    public static void main(String[] args){
        Estudiante alumno= new Estudiante("Fabian",21,9.5);

        try {
            alumno.setNombre("Irene");
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
        try{
            alumno.setEdad(20);
        }catch(IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
        try {
            alumno.setNota(10.0);
        }catch(IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
        alumno.mostrarInformacion();
        System.out.println("Total Estudiantes: "+alumno.getTotalEstudiantes());
    }
}
