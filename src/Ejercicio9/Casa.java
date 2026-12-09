package Ejercicio9;

public class Casa {
    private String direccion;

    public Casa(String direccion) {
        this.direccion = direccion;
    }

    public class Habitacion {
        private String nombre;

        public Habitacion(String nombre) {
            this.nombre = nombre;
        }

        public void imprimir() {
            System.out.println("Habitación: " + nombre + " | Dirección: " + direccion);
        }
    }

    public static class Constructora {
        private String nombre;

        public Constructora(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }
    }
}
