package EjerciciosProgramacion.Ejercicio6_RefereciasYParametros;

public class Caja {
    private String contenido;

    public Caja(String contenido) {
        this.contenido = contenido;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        if (contenido == null|| contenido.trim().isEmpty()){
            throw new NullPointerException("No puede ser nulo o vacio");
        }
        this.contenido = contenido;
    }
}
