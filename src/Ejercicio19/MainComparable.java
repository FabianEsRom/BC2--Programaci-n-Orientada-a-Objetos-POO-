package Ejercicio19;

import java.util.Arrays;

public class MainComparable {
    public static void main(String[] args) {
        Corredor[] carrera = {
                new Corredor("Carlos", 12.4),
                new Corredor("Elena", 11.2),
                new Corredor("David", 13.0),
                new Corredor("Beatriz", 11.8),
                new Corredor("Alberto", 12.1)
        };

        Arrays.sort(carrera);
        System.out.println(Arrays.toString(carrera));
    }
}
