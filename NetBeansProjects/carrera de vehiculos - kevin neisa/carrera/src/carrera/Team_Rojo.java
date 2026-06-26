
package carrera;

/**
 *
 * @author KEVIN
 */
public class Team_Rojo extends Thread{
    
    int num_entero;
    
    public Team_Rojo (String Nombre){
        super(Nombre);
    }
    
    @Override
    public void run(){
        
        for(int i = 0; i <= num_entero; i++){
            System.out.println(i + " " + this.getName());
        
            try{
             Team_Rojo.sleep(3000);
             }catch(InterruptedException e){
            System.out.println("Error en el carro1: " + e);
            }
        }
        System.out.println("");
        
    }
    
    public void ValorDeLaCondicion(int valor){
        
        this.num_entero = valor;
        
    }
    
}
