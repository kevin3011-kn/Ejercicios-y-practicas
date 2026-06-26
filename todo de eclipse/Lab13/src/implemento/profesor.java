package implemento;

public class profesor extends persona {

	private String materia;
	
	public profesor(String nombre, String primerApellido, String segundoApellido, int edad, String materia) {
		
		super(nombre, primerApellido, segundoApellido,  edad);
		this.materia=materia;
		
	}

	
	public  String adicionar() {
		return null;
	}
	
	public void mostrardatos() {
		  System.out.println("el nombre del profesor es :" + getNombre());
		  System.out.println("el primer apellido es: "+ getPrimerApellido());
		  System.out.println("el segundo apellido es:"+ getSegundoApellido());
		  System.out.println("la edad es:"+ getEdad());
		  System.out.println("la asignatura que dicta es:"+ materia);
		  
	  }
		
	

}
