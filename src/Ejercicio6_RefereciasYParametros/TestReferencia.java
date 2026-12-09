package EjerciciosProgramacion.Ejercicio6_RefereciasYParametros;

public class TestReferencia {
    public static void modificar(Caja c){
        c.setContenido("modificado");
    }
    public static void reasignar(Caja c){
        c = new Caja("nueva");
    }
    public static void incrementar(int n){
        n +=10;
    }
    public static void main(String[] args){
        Caja micaja = new Caja("inicial");
        int numero =5;
        modificar(micaja);
        System.out.println("Despues de modificar: "+micaja.getContenido());
        reasignar(micaja);
        System.out.println("Despues de reasignar: "+micaja.getContenido());
        incrementar(numero);
        System.out.println("Despues de incrementar: "+numero);
        System.out.println("--------------------------------------------");

        Caja a= new Caja("libros");
        Caja b = a;
        b.setContenido("ropa");
        System.out.println("Contenido de 'a' tras modificar 'b': "+a.getContenido());
        System.out.println("---------------------------------------------");

        Caja c = null;
        try {
            System.out.println(c.getContenido());
        }catch (NullPointerException e){
            System.out.println("Excepcion capturada no se puede llamar al metodo ("+e.getMessage()+").");
        }

    }
}
