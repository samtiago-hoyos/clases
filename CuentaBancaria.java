
public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular,double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double m){
        saldo += m;
    }

    public void mostrarSaldo(){
        System.out.println("Saldo: " + saldo);
    }
}
