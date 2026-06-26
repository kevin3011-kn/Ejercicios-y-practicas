package docentes;

public class DocenteVinculacionEspecial {
	 private String nombre;
	    private String apellido;
	    private String nivelEstudios;
	    private double salario;

	    public DocenteVinculacionEspecial(String nombre, String apellido, String nivelEstudios) {
	        this.nombre = nombre;
	        this.apellido = apellido;
	        this.nivelEstudios = nivelEstudios;
	        switch (nivelEstudios) {
	            case "Doctorado":
	                this.salario = 0.85 * 7000000;
	                break;
	            case "Maestría":
	                this.salario = 0.85 * 5000000;
	                break;
	            case "Especialización":
	                this.salario = 0.85 * 4000000;
	                break;
	            default:
	                this.salario = 0.85 * 3000000;
	                break;
	        }
	    }

	    public String getNombre() {
	        return nombre;
	    }

	    public String getApellido() {
	        return apellido;
	    }

	    public String getNivelEstudios() {
	        return nivelEstudios;
	    }

	    public double getSalario() {
	        return salario;
	    }

}
