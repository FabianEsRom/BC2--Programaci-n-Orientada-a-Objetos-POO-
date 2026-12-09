package Ejercicio13;

public class Bicicleta {
    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    public Bicicleta(String marca, Rueda delantera, Rueda trasera) {
        this.marca = marca;
        this.delantera = delantera;
        this.trasera = trasera;
    }

    public void mostrar() {
        System.out.println("Bici " + marca + " con ruedas de " + delantera.getDiametro() + " y " + trasera.getDiametro());
    }
}
