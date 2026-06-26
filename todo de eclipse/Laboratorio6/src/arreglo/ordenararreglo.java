package arreglo;

import java.util.Scanner;

public class ordenararreglo {
	private int[] arreglo;
    private int n;

    public int[] getArreglo() {
		return arreglo;
	}

	public void setArreglo(int[] arreglo) {
		this.arreglo = arreglo;
	}

	public int getN() {
		return n;
	}

	public void setN(int n) {
		this.n = n;
	}

	public ordenararreglo(int n) {
        this.n = n;
        arreglo = new int[n];
    }

    public void leerArreglo() {
        @SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese los " + n + " numeros separados por un espacio:");
        for (int i = 0; i < n; i++) {
            arreglo[i] = scanner.nextInt();
        }
    }

    public void ordenarAscendente() {
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j < n; j++) {
                if (arreglo[j] < arreglo[i]) {
                    int temp = arreglo[i];
                    arreglo[i] = arreglo[j];
                    arreglo[j] = temp;
                }
            }
        }
    }

    public void ordenarDescendente() {
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j < n; j++) {
                if (arreglo[j] > arreglo[i]) {
                    int temp = arreglo[i];
                    arreglo[i] = arreglo[j];
                    arreglo[j] = temp;
                }
            }
        }
    }

    public void imprimirArreglo() {
        System.out.print("[");
        for (int i = 0; i < n; i++) {
            if (i < n-1) {
                System.out.print(arreglo[i] + ", ");
            } else {
                System.out.print(arreglo[i]);
            }
        }
        System.out.println("]");
    }

}
