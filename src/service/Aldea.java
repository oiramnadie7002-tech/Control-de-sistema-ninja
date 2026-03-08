package service;
import model.Mission;
import java.util.ArrayList;
public class Aldea {
    private String nombre;
    private ArrayList<Mission>missiones;
            
     public Aldea(String Nombre){
         this.nombre= Nombre;
         missiones=new ArrayList<>();
     }
     public void agregarMision(Mission m){
         missiones.add(m);
     }
        public void mostrarMissiones(){
            System.out.println("Aldea: "+nombre);
            for(Mission m: missiones){
                m.mostrarMissiones();
                System.out.println("-----------------------------");
            }
        }
}
