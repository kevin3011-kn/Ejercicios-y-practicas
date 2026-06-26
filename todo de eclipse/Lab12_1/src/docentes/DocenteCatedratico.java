package docentes;

public class DocenteCatedratico {
	private String nombre;
    private String apellido;
    private String nivelEstudios;
    private int horasDictadas;
    private double valorHora;
    
    

    public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getApellido() {
		return apellido;
	}



	public void setApellido(String apellido) {
		this.apellido = apellido;
	}



	public String getNivelEstudios() {
		return nivelEstudios;
	}



	public void setNivelEstudios(String nivelEstudios) {
		this.nivelEstudios = nivelEstudios;
	}



	public int getHorasDictadas() {
		return horasDictadas;
	}



	public void setHorasDictadas(int horasDictadas) {
		this.horasDictadas = horasDictadas;
	}



	public double getValorHora() {
		return valorHora;
	}



	public void setValorHora(double valorHora) {
		this.valorHora = valorHora;
	}



	public DocenteCatedratico(String nombre, String apellido, String nivelEstudios, int horasDictadas) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nivelEstudios = nivelEstudios;
        this.horasDictadas = horasDictadas;
        switch (nivelEstudios) {
            case "Doctorado":
                this.valorHora = 0.7 * 7000000 / 40;
                break;
            case "Maestría":
                this.valorHora = 0.7 * 5000000 / 40;
                break;
            case "Especialización":
                this.valorHora = 0.7 * 4000000 / 40;
                break;
            default:
                this.valorHora = 0.7 * 3000000 / 40;
                break;
            
        }
        
    }
}
