package implemento;

public class estudiante extends persona{
	
	private double nota;
	
	public estudiante(String nombre, String primerApellido, String segundoApellido, int edad, double nota) {
		super(nombre, primerApellido, segundoApellido,  edad);
		this.nota=nota;
	}

	
	public  String adicionar() {
		return null;
	}
	
	public void mostrardatos3() {
		  System.out.println("\nel nombre del estudiante es:" + getNombre());
		  System.out.println("el primer apellido es: "+ getPrimerApellido());
		  System.out.println("el segundo apellido es:"+ getSegundoApellido());
		  System.out.println("la edad es:"+ getEdad());
		  System.out.println("la nota final es:"+ nota+ "\n");
		  
	  }
		
	
}
