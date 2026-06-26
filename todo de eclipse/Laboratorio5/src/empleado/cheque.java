package empleado;

public class cheque {
     private int identificacion;
     private String nombre;
     private String apellido;
     private double salario;
     public int getIdentificacion() {
		return identificacion;
	}




	public void setIdentificacion(int identificacion) {
		this.identificacion = identificacion;
	}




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




	public double getSalario() {
		return salario;
	}




	public void setSalario(double salario) {
		this.salario = salario;
	}




	public double getSubsidio() {
		return subsidio;
	}




	public void setSubsidio(double subsidio) {
		this.subsidio = subsidio;
	}




	public double getChequeMensual() {
		return chequeMensual;
	}




	public void setChequeMensual(double chequeMensual) {
		this.chequeMensual = chequeMensual;
	}




	private double subsidio;
     private double chequeMensual;
     
    

	
	void total(double salario) {
       
        if (salario < 500000.00) {
             subsidio = salario * 0.25;
            chequeMensual = salario + subsidio;
            System.out.println("El subsidio de trabajo es: " + subsidio+" " +"y su sueldo total es de:"+" "+chequeMensual);
        } else {
            double bono = salario * 0.10;
            chequeMensual = salario + bono;
            System.out.println("El subsidio de trabajo es: " + bono+" " +"y su sueldo total es de:"+" "+chequeMensual);
        }
       
    }


}
