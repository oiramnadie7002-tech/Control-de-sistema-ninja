package model;
public class Ninja {
    private String nombre;
    private String rango; //chunnin, gennin
    private int chakra;
    private int experiencia;
    
    public Ninja(String nombre, String rango, int chakra){
        this.nombre=nombre;
        this.rango=rango;
        this.chakra=chakra;
        this.experiencia=0;
    } 
    
    public int calcularPoder(){
        if(rango.equalsIgnoreCase("Chunnin")){
        return chakra*2+experiencia;
    }
        return chakra+experiencia;
    }
    
    public void ganarExperiencia(int puntos){
        experiencia+=puntos;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void mostrarInfo(){
        System.out.println(nombre+
         "|Rango: "+rango+
         "|Chakra: "+chakra+
         "|Experiencia: "+experiencia+
         "|Poder: "+calcularPoder());
    }
}
