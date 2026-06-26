package docentes;

public class DocenteDePlanta {
	private String nombre;
    private String apellido;
    private String nivelEstudios;
    private double salario;

    public DocenteDePlanta(String nombre, String apellido, String nivelEstudios) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nivelEstudios = nivelEstudios;
        switch (nivelEstudios) {
            case "Doctorado":
                this.salario = 7000000;
                break;
            case "Maestría":
                this.salario = 5000000;
                break;
            case "Especialización":
                this.salario = 4000000;
                break;
            default:
                this.salario = 3000000;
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
