
public class Estudiante {
    private String nombre;
    private double nota;

    public Estudiante(String nombre,double nota){
        this.nombre = nombre;
        this.nota = nota;
    }

    public void verificar(){
        if(nota>=3) System.out.println("Aprobó");
        else System.out.println("No aprobó");
    }
}
