package EjerciciosProgramacion.Ejercicio2_CuentaBancaria;

public class CuentaBancaria {
    private String titular;
    private Double saldoInicial;

    public CuentaBancaria(String titular, Double saldoInicial) {
        if(saldoInicial<0){
            throw new IllegalArgumentException("El saldo no puede ser negativo");
        }
        this.titular = titular;
        this.saldoInicial = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public Double getSaldoInicial() {
        return saldoInicial;
    }

    public void setTitular(String titular) {
        if(titular == null || titular.trim().isEmpty()){
            throw new IllegalArgumentException("El titular no puede ser nulo ni estar vacio");
        }
        this.titular = titular;
    }

    public void retirar(double cantidad){
        if(cantidad<=0){
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        if(cantidad>saldoInicial){
            throw new IllegalArgumentException("La cantidad a retirar no puede superar el saldo inicial");
        }
        saldoInicial-=cantidad;
    }
    public void ingresar(double cantidad){
        if(cantidad<=0){
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        saldoInicial+=cantidad;
    }
    public void mostrarInformacion(){
        System.out.println(toString());
    };
    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "titular='" + titular + '\'' +
                ", saldoInicial=" + saldoInicial +
                '}';
    }
}
