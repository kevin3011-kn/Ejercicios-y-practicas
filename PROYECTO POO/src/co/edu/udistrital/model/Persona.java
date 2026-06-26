package co.edu.udistrital.model;

public class Persona {
	
	private String Genero;
	private String nombre;
	private String apellidos;
	private String direccion;
	private String telefono;
	private String email;
	private String usuario;
	private String Contraseña;
	
	
	public Persona(String Genero,String nombre, String apellidos, String direccion, String telefono, String email,String usuario,String contraseña) {
		
		this.usuario = usuario;
		this.Contraseña=contraseña;
		this.Genero = Genero;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.direccion = direccion;
		this.telefono = telefono;
		this.email = email;
	}
	
	

	public String getUsuario() {
		return usuario;
	}



	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}



	public String getContraseña() {
		return Contraseña;
	}



	public void setContraseña(String contraseña) {
		Contraseña = contraseña;
	}



	public String getGenero() {
		return Genero;
	}



	public void setGenero(String genero) {
		Genero = genero;
	}



	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}



}
