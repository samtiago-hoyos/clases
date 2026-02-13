
public class Computador {
    private String marca;

    public Computador(String marca){
        this.marca = marca;
    }

    public void encender(){
        System.out.println("PC " + marca + " encendido");
    }
}
