
public class Celular {
    private String marca;
    private String modelo;

    public Celular(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }

    public void llamar(){
        System.out.println("Llamando desde " + marca + " " + modelo);
    }

    public String getMarca(){ return marca; }
    public void setMarca(String marca){ this.marca = marca; }
}
