
public class Mascota {
    private String nombre;
    private String tipo;

    public Mascota(String nombre,String tipo){
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public void sonido(){
        System.out.println(nombre + " hace sonido");
    }
}
