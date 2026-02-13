
public class Puerta {
    private boolean abierta;

    public Puerta(){
        abierta=false;
    }

    public void abrir(){
        abierta=true;
        System.out.println("Puerta abierta");
    }
}
