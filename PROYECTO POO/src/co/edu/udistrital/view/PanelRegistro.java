package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class PanelRegistro extends JPanel{
	
	
	private JLabel nombres1;
	private JLabel apellidos1;
	private JLabel direccion1;
	private JLabel correo1;
	private JLabel telefono1;
	private JLabel genero;
	private JTextField nombres;
	private JTextField apellidos;
	private JTextField direccion;
	private JTextField correo;
	private JTextField telefono;
	private JTextField genero1;
	private JButton añadirPersona;
	private JButton guardarPersona;
	private JButton atras;
	private JLabel Lportada;
	
	
	public PanelRegistro() {
			setLayout(null);
			setBackground(Color.WHITE);
			setBorder(new TitledBorder("Modulo Registro"));
			inicializarComponentes();
			setVisible(false);
		}

	public void inicializarComponentes() {
		
		genero1 = new JTextField();
		genero1.setBounds(150, 50, 200, 30);
		genero1.setForeground(Color.black);
		add(genero1);
		
		genero = new JLabel("Genero");
		genero.setBounds(50,50, 150, 30);
		genero.setForeground(Color.black);
		add(genero);
		
		nombres = new JTextField();
		nombres.setBounds(150, 100, 200, 30);
		nombres.setForeground(Color.black);
		add(nombres);
		
		nombres1 = new JLabel("Nombre:");
		nombres1.setBounds(50,100, 150, 30);
		nombres1.setForeground(Color.black);
		add(nombres1);
		
		apellidos = new JTextField();
		apellidos.setBounds(150, 140, 200, 30);
		apellidos.setForeground(Color.black);
		add(apellidos);
		
		apellidos1 = new JLabel("Apellido:");
		apellidos1.setBounds(50, 140, 200, 30);
		apellidos1.setForeground(Color.black);
		add(apellidos1);
		
		direccion = new JTextField();
		direccion.setBounds(150, 180, 200, 30);
		direccion.setForeground(Color.black);
		add(direccion);
		
		direccion1 = new JLabel("Direccion:");
		direccion1.setBounds(50, 180, 200, 30);
		direccion1.setForeground(Color.black);
		add(direccion1);
		
		correo = new JTextField();
		correo.setBounds(150, 230, 200, 30);
		correo.setForeground(Color.black);
		add(correo);
		correo1 = new JLabel("Correo:");
		correo1.setBounds(50, 230, 200, 30);
		correo1.setForeground(Color.black);
		add(correo1);
		
		telefono = new JTextField();
		telefono.setBounds(150, 270, 200, 30);
		telefono.setForeground(Color.black);
		add(telefono);
		telefono1 = new JLabel("Telefono:");
		telefono1.setBounds(50, 270, 200, 30);
		telefono1.setForeground(Color.black);
		add(telefono1);
		
		añadirPersona = new JButton("Añadir Persona");
		añadirPersona.setBounds(500, 120, 190, 40);
		añadirPersona.setForeground(Color.black);
		añadirPersona.setBackground(Color.red);
		añadirPersona.setBorder(null);
		añadirPersona.setActionCommand("NUEVO_USUARIO");
		add(añadirPersona);
		
		guardarPersona = new JButton("CONTINUAR");
		guardarPersona.setBounds(100, 350, 190, 40);
		guardarPersona.setForeground(Color.black);
		guardarPersona.setBackground(Color.red);
		guardarPersona.setBorder(null);
		guardarPersona.setActionCommand("VALIDAR3");
		add(guardarPersona);
		
		atras = new JButton("atras");
		atras.setBounds(350, 350, 120, 40);
		atras.setForeground(Color.black);
		atras.setBackground(Color.red);
		atras.setBorder(null);
		atras.setActionCommand("validarAtras1");
		add(atras);
		
		ImageIcon portada = new ImageIcon ("src\\imagenes\\portada2.jpg");
		ImageIcon logo = new ImageIcon(portada.getImage().getScaledInstance(1200,700,Image.SCALE_AREA_AVERAGING)); 
		Lportada = new JLabel(logo);
		Lportada.setBounds(0,0,1200,700);
		add(Lportada);
		
		
		
		
		

		
		
		
	}
	
	
	

	public JLabel getGenero() {
		return genero;
	}

	public void setGenero(JLabel genero) {
		this.genero = genero;
	}

	public JTextField getGenero1() {
		return genero1;
	}

	public void setGenero1(JTextField genero1) {
		this.genero1 = genero1;
	}

	public JButton getAtras() {
		return atras;
	}

	public void setAtras(JButton atras) {
		this.atras = atras;
	}

	public JLabel getNombres1() {
		return nombres1;
	}

	public void setNombres1(JLabel nombres1) {
		this.nombres1 = nombres1;
	}

	public JLabel getApellidos1() {
		return apellidos1;
	}

	public void setApellidos1(JLabel apellidos1) {
		this.apellidos1 = apellidos1;
	}

	public JLabel getDireccion1() {
		return direccion1;
	}

	public void setDireccion1(JLabel direccion1) {
		this.direccion1 = direccion1;
	}

	public JLabel getCorreo1() {
		return correo1;
	}

	public void setCorreo1(JLabel correo1) {
		this.correo1 = correo1;
	}

	public JLabel getTelefono1() {
		return telefono1;
	}

	public void setTelefono1(JLabel telefono1) {
		this.telefono1 = telefono1;
	}

	public JTextField getNombres() {
		return nombres;
	}

	public void setNombres(JTextField nombres) {
		this.nombres = nombres;
	}

	public JTextField getApellidos() {
		return apellidos;
	}

	public void setApellidos(JTextField apellidos) {
		this.apellidos = apellidos;
	}

	public JTextField getDireccion() {
		return direccion;
	}

	public void setDireccion(JTextField direccion) {
		this.direccion = direccion;
	}

	public JTextField getCorreo() {
		return correo;
	}

	public void setCorreo(JTextField correo) {
		this.correo = correo;
	}

	public JTextField getTelefono() {
		return telefono;
	}

	public void setTelefono(JTextField telefono) {
		this.telefono = telefono;
	}

	public JButton getAñadirPersona() {
		return añadirPersona;
	}

	public void setAñadirPersona(JButton añadirPersona) {
		this.añadirPersona = añadirPersona;
	}

	public JButton getGuardarPersona() {
		return guardarPersona;
	}

	public void setGuardarPersona(JButton guardarPersona) {
		this.guardarPersona = guardarPersona;
	}

	public JLabel getLportada() {
		return Lportada;
	}

	public void setLportada(JLabel lportada) {
		Lportada = lportada;
	}
	
	
	
	
	





	
}
