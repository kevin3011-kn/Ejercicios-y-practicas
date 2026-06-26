package Estudiantes;

import java.io.Serializable;

public class Estudiante implements Serializable{
	
	
	    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		private String nombre;
	    private String apellido;
	    private int codigo;
	    private double notaParcial1;
	    private double notaParcial2;
	    private double notaFinal;

	    public Estudiante(String nombre, String apellido, int codigo, double notaParcial1, double notaParcial2, double notaFinal) {
	        this.nombre = nombre;
	        this.apellido = apellido;
	        this.codigo = codigo;
	        this.notaParcial1 = notaParcial1;
	        this.notaParcial2 = notaParcial2;
	        this.notaFinal = notaFinal;
	    }

	    public String getNombre() {
	        return nombre;
	    }

	    public String getApellido() {
	        return apellido;
	    }

	    public int getCodigo() {
	        return codigo;
	    }

	    public double getNotaParcial1() {
	        return notaParcial1;
	    }

	    public double getNotaParcial2() {
	        return notaParcial2;
	    }

	    public double getNotaFinal() {
	        return notaFinal;
	    }

	    public double NotaDefinitiva() {
	        return 0.35 * notaParcial1 + 0.35 * notaParcial2 + 0.3 * notaFinal;
	    }

	    @Override
	    public String toString() {
	        return nombre + " " + apellido + " (" + codigo + "): " + NotaDefinitiva();
	    }
	

}
