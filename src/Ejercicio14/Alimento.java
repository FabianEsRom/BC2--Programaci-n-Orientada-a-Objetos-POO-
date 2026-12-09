package Ejercicio14;

import java.time.LocalDate;

public class Alimento extends Producto {
    private LocalDate fechaCaducidad;

    public Alimento(String nombre, double precio, int cantidad, LocalDate fechaCaducidad) {
        super(nombre, precio, cantidad);
        if (fechaCaducidad == null) throw new IllegalArgumentException("Fecha no puede ser nula");
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println(" | Caduca: " + fechaCaducidad);
    }
}
