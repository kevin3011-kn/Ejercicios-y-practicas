package calculo;

public class Docente {
	private String nombre;
    private String apellido;
    private String nivelEstudios;
    private String tipoContratacion;
    private int horasDictadas;

    public Docente(String nombre, String apellido, String nivelEstudios, String tipoContratacion, int horasDictadas) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.nivelEstudios = nivelEstudios;
        this.tipoContratacion = tipoContratacion;
        this.horasDictadas = horasDictadas;
    }

    public double calcularSalario() {
        double salario = 0.0;

        switch (nivelEstudios) {
            case "Doctorado":
                salario = 7000000.0;
                break;
            case "Maestría":
                salario = 5000000.0;
                break;
            case "Especialización":
                salario = 4000000.0;
                break;
            default:
                salario = 3000000.0;
                break;
        }

        switch (tipoContratacion) {
            case "De planta":
                break;
            case "Vinculación especial":
                salario *= 0.85;
                break;
            case "Catedrático":
                salario = salario * horasDictadas * 4.0 / 40.0 * 0.7;
                break;
        }

        return salario;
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

    public String getTipoContratacion() {
        return tipoContratacion;
    }

    public int getHorasDictadas() {
        return horasDictadas;
    }

}
