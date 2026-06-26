
package carrera;

/**
 *
 * @author KEVIN
 */
public class Team_Azul implements Runnable{
    
    int parametro;
    
   
    @Override
    public void run(){
        
        String nombreHilo = Thread.currentThread().getName();
        
        for(int i = 0; i<=parametro;i++){
           System.out.println(i + " "+nombreHilo);
           
           try{
             Thread.sleep(3000);
             }catch(InterruptedException e){
            System.out.println("Error en el carro1: " + e);
            }
           
        }
        System.out.println("");
    }
    public void  Condicioninicial(int valor){
        this.parametro=valor;
    }

    
    
}
