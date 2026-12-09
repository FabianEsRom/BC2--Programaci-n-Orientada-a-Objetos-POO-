package EjerciciosProgramacion.Ejercicio5_Profesor;

import EjerciciosProgramacion.Ejercicio4_Estudiante.TestEstudiante;

public class Profesor {
    public static void main(String[] args){
        TestProfesor profe= new TestProfesor("Fabian", 2300,"Calle Gamazo");
        try {
            profe.setSalario(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: "+e.getMessage());
        }
        profe.mostrarInformacion();
    }
}
