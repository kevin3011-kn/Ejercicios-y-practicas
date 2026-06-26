package juego_simon;

import java.io.Serializable;

public class documento implements Serializable {
	
	
    private int puntuacion;
    
    public documento( int puntuacion) {
        
        this.puntuacion= puntuacion;
    }
    

 


	public int getPuntuacion() {
        return puntuacion;
    }
    

}
