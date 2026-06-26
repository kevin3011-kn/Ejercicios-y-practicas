
package carrera;

/**
 *
 * @author KEVIN
 */
public class Carrera {

   
    public static void main(String[] args) {
        System.out.println("Bienvenido a la carrera - COMPITEN DOS EQUIPOS CON 3 VEHICULOS CADA UNO ");
         System.out.println("");
        System.out.println("En sus marcas ");
         System.out.println("");
        System.out.println("listos");
         System.out.println("");
        System.out.println("¡¡¡¡YAAAA!!! ");
        
          System.out.println("");
          
        Team_Rojo TeamRojo_carro1 = new Team_Rojo(" TeamRojo_carro1");
        Team_Rojo TeamRojo_carro2 = new Team_Rojo(" TeamRojo_carro2");
        Team_Rojo TeamRojo_carro3 = new Team_Rojo(" TeamRojo_carro3");
        Team_Azul vehiculo1 = new Team_Azul();
        Team_Azul vehiculo2 = new Team_Azul();
        Team_Azul vehiculo3 = new Team_Azul();
        
        
        Thread TeamAzul_carro1 = new Thread(vehiculo1,"TeamAzul_carro1");
        Thread TeamAzul_carro2 = new Thread(vehiculo2,"TeamAzul_carro2");
        Thread TeamAzul_carro3 = new Thread(vehiculo3,"TeamAzul_carro3");
        
        
        
        TeamRojo_carro1.ValorDeLaCondicion(10);
        TeamRojo_carro2.ValorDeLaCondicion(10);
        TeamRojo_carro3.ValorDeLaCondicion(10);
        vehiculo1.Condicioninicial(10);
        vehiculo2.Condicioninicial(10);
        vehiculo3.Condicioninicial(10);
       
        
        
        TeamRojo_carro1.start();
         
        try{
            TeamRojo_carro1.sleep(1000);
        }catch(InterruptedException e){
        System.out.println("Error en el carro1: " + e);
        }

        
        TeamRojo_carro2.start();
        
        try{
            TeamRojo_carro2.sleep(1000);
        }catch(InterruptedException e){
        System.out.println("Error en el carro1: " + e);
        }
        
        
        TeamRojo_carro3.start();
        
         try{
            TeamRojo_carro3.sleep(1000);
        }catch(InterruptedException e){
        System.out.println("Error en el carro1: " + e);
        }
         
         
        
        TeamAzul_carro1.start();
        
        try{
            TeamAzul_carro1.sleep(1000);
        }catch(InterruptedException e){
        System.out.println("Error en el carro1: " + e);
        }
         
        TeamAzul_carro2.start();
        
        try{
            TeamAzul_carro2.sleep(1000);
        }catch(InterruptedException e){
        System.out.println("Error en el carro1: " + e);
        }
          
        TeamAzul_carro3.start();
        
        try{
            TeamAzul_carro3.sleep(1000);
        }catch(InterruptedException e){
        System.out.println("Error en el carro1: " + e);
        }
         
       
    }
    
}
