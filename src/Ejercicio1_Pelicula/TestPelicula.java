package EjerciciosProgramacion.Ejercicio1_Pelicula;

public class TestPelicula {
    public static void main(String[] args){
        Pelicula pelicula = new Pelicula("Origen","Christopher Nolan", 148);

        System.out.println("Datos de la pelicula:");

        //Modificar atributos
        //Usamos el try para probar los cambios si no lanza la excepcion
        try {
            pelicula.setTitulo("Interstellar");
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: "+e.getMessage());;
        }
        try {
            pelicula.setDirector("");
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: "+e.getMessage());;
        }
        try {
            pelicula.setDuracionMinutos(-10);
        }catch (IllegalArgumentException e){
            System.out.println("ERROR: "+e.getMessage());;
        }
        pelicula.mostrarInformacion();
        //pelicula.setDuracionMinutos(169);
        /*System.out.println(pelicula);

        //Mostrar la informacion con elegancia, llamando al get trayendo los valores.
        System.out.println("Titulo: "+pelicula.getTitulo());
        System.out.println("Director: "+pelicula.getDirector());
        System.out.println("Duracion: "+pelicula.getDuracionMinutos());*/
    }
}
