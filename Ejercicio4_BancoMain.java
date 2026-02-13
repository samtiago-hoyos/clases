
public class Ejercicio4_BancoMain {
    public static void main(String[] args) {
        CuentaBancaria c = new CuentaBancaria("Santi",1000);
        c.depositar(500);
        c.mostrarSaldo();
    }
}
