
public class Carro {
    private String marca;
    private int velocidad;

    public Carro(String marca){
        this.marca = marca;
        this.velocidad = 0;
    }

    public void acelerar(){
        velocidad += 10;
        System.out.println("Velocidad: " + velocidad);
    }

    public int getVelocidad(){ return velocidad; }
}
