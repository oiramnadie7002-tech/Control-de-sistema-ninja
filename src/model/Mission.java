package model; 
import java.util.ArrayList;
public class Mission {
    private static int contador=0;
    private int id;
    private String descripcion;
    private Rango rango;
    private ArrayList<Ninja> equipo;
    private boolean completada;

    public Mission(String descripcion, Rango rango){
        this.id=++contador;
        this.descripcion=descripcion;
        this.rango=rango;
        this.equipo=new ArrayList<>();
        this.completada=false;
    }

    public void agregarNinja(Ninja ninja){
        equipo.add(ninja);
    }

    public void completarMision(){
        if (!completada) {
            completada=true;
            for(Ninja n: equipo){
                n.ganarExperiencia(50);
            }
        }
        
    }

    public void mostrarMissiones(){
        System.out.println("Mision ID: "+id+
         "|Descripcion: "+descripcion+
         "|Rango: "+rango+
         "|Estado: "+(completada ? "Completada" : "Pendiente"));
        System.out.println("Equipo:");
        for(Ninja n: equipo){
            n.mostrarInfo();
        }
    }

}
