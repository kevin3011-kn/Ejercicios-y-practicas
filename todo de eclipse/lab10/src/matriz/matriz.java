package matriz;

import java.util.Scanner;

public class matriz {
	
private int[][] matriz = new int[3][3];
    
    int det = 0;
    
    public int calcularDeterminanteIterativo() {
        det = 0;
        det += matriz[0][0] * matriz[1][1] * matriz[2][2];
        det += matriz[0][1] * matriz[1][2] * matriz[2][0];
        det += matriz[0][2] * matriz[1][0] * matriz[2][1];
        det -= matriz[0][2] * matriz[1][1] * matriz[2][0];
        det -= matriz[0][0] * matriz[1][2] * matriz[2][1];
        det -= matriz[0][1] * matriz[1][0] * matriz[2][2];
        return det;
    }
    
    public int calcularDeterminanteRecursivo() {
        int det = 0;
        det += matriz[0][0] * (matriz[1][1] * matriz[2][2] - matriz[1][2] * matriz[2][1]);
        det -= matriz[0][1] * (matriz[1][0] * matriz[2][2] - matriz[1][2] * matriz[2][0]);
        det += matriz[0][2] * (matriz[1][0] * matriz[2][1] - matriz[1][1] * matriz[2][0]);
        return det;
    }
}
