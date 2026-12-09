package EjerciciosProgramacion.Ejercicio1_Pelicula;

public class Pelicula {
    private String titulo;
    private String director;
    private int duracionMinutos;

    public Pelicula(String titulo, String director, int duracionMinutos) {
        this.titulo = titulo;
        this.director = director;
        this.duracionMinutos = duracionMinutos;
    }

    //Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        //trim() quita los espacios en blanco y isEmpty significa vacio
        if(titulo == null || titulo.trim().isEmpty()){
            throw new IllegalArgumentException("El titulo no puede ser nulo ni estar vacio");
        }
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if(director == null || director.trim().isEmpty()){
            throw new IllegalArgumentException("El director no puede ser nulo ni estar vacio");
        }
        this.director = director;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if(duracionMinutos <= 0){
            throw new IllegalArgumentException("La duracion debe ser mayor que 0 minutos");
        }
        this.duracionMinutos = duracionMinutos;
    }

    //Metodo mostrar informacion
    public void mostrarInformacion(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "EjerciciosProgramacion.EjerciciosProgramacion.Ejercicio2_CuentaBancaria.Ejercicio2_CuentaBancaria.Ejercicio1_Pelicula.Pelicula{" +
                "titulo='" + titulo + '\''+
                ", director='" + director + '\'' +
                ", duracionMinutos=" + duracionMinutos +
                '}';
    }
}