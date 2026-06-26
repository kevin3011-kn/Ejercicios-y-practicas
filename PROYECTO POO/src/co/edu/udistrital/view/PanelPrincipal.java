package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class PanelPrincipal extends JPanel {
	
	private JButton iniciarSesion;
	private JButton registro;
	private JButton salir;
	private JLabel Nombre;
	private JLabel Lema;
	private JLabel Descripcion;
	private JLabel Descripcion1;
	private JLabel Descripcion2;
	private JLabel gif;
	private JLabel Lportada;
	

	Font fuente = new Font ("Broadway",Font.BOLD,32);
	Font fuente1 = new Font ("Broadway",Font.BOLD,18);
	
	
	public PanelPrincipal() {
		
		setLayout(null);
		setBackground(Color.WHITE);
		setBorder(new TitledBorder("Modulo Principal"));
		inicializarComponentes();
		setVisible(true);
	}
	
	public void inicializarComponentes() {
		
		Nombre = new JLabel("MERCA RAPIDO");
		Nombre.setBounds(50, 40, 400, 30);
		Nombre.setForeground(Color.blue);
		Nombre.setFont(fuente);
		add(Nombre);
		
		Lema = new JLabel("-Pensamos en su segunda opcion-");
		Lema.setBounds(50, 70, 250, 30);
		Lema.setForeground(Color.black);
		add(Lema);
		
		Descripcion = new JLabel("Somos una tienda en linea");
		Descripcion.setBounds(600, 150, 500, 50);
		Descripcion.setForeground(Color.black);
		Descripcion.setFont(fuente1);
		add(Descripcion);
		Descripcion1 = new JLabel("en la que ofrecemos gran variedad de productos");
		Descripcion1.setBounds(530, 180, 550, 50);
		Descripcion1.setForeground(Color.black);
		Descripcion1.setFont(fuente1);
		add(Descripcion1);
		Descripcion2 = new JLabel("para que puedas mercar desde la facilidad de tu hogar");
		Descripcion2.setBounds(500, 210, 600, 50);
		Descripcion2.setForeground(Color.black);
		Descripcion2.setFont(fuente1);
		add(Descripcion2);
		
		
		
		iniciarSesion = new JButton("Iniciar Sesión");
		iniciarSesion.setBounds(150, 470, 190, 70);
		iniciarSesion.setForeground(Color.black);
		iniciarSesion.setBackground(Color.red);
		iniciarSesion.setBorder(null);
		iniciarSesion.setActionCommand("VALIDAR");
		add(iniciarSesion);
		
		registro = new JButton("Nuevo usuario");
		registro.setBounds(500, 470, 190, 70);
		registro.setForeground(Color.black);
		registro.setBackground(Color.red);
		registro.setBorder(null);
		registro.setActionCommand("VALIDAR2");
		add(registro);
		
		salir = new JButton("salir");
		salir.setBounds(780, 470, 190, 70);
		salir.setForeground(Color.black);
		salir.setBackground(Color.red);
		salir.setBorder(null);
		salir.setActionCommand("salir");
		add(salir);
		
		ImageIcon gif2 = new ImageIcon ("src\\imagenes\\compras.gif");
		ImageIcon logo1 = new ImageIcon(gif2.getImage().getScaledInstance(170,200,Image.SCALE_AREA_AVERAGING)); 
		gif = new JLabel(logo1);
		gif.setBounds(0,0,200,200);
		add(gif);
		
		ImageIcon portada = new ImageIcon ("src\\imagenes\\portada.jpg");
		ImageIcon logo = new ImageIcon(portada.getImage().getScaledInstance(1200,700,Image.SCALE_AREA_AVERAGING)); 
		Lportada = new JLabel(logo);
		Lportada.setBounds(0,0,1200,700);
		add(Lportada);
		
	
		
	}
	

	public JButton getSalir() {
		return salir;
	}

	public void setSalir(JButton salir) {
		this.salir = salir;
	}

	public JButton getIniciarSesion() {
		return iniciarSesion;
	}

	public void setIniciarSesion(JButton iniciarSesion) {
		this.iniciarSesion = iniciarSesion;
	}

	public JButton getRegistro() {
		return registro;
	}

	public void setRegistro(JButton registro) {
		this.registro = registro;
	}

	public JLabel getNombre() {
		return Nombre;
	}

	public void setNombre(JLabel nombre) {
		Nombre = nombre;
	}

	public JLabel getLema() {
		return Lema;
	}

	public void setLema(JLabel lema) {
		Lema = lema;
	}

	public JLabel getDescripcion() {
		return Descripcion;
	}

	public void setDescripcion(JLabel descripcion) {
		Descripcion = descripcion;
	}

	public JLabel getDescripcion1() {
		return Descripcion1;
	}

	public void setDescripcion1(JLabel descripcion1) {
		Descripcion1 = descripcion1;
	}

	public JLabel getDescripcion2() {
		return Descripcion2;
	}

	public void setDescripcion2(JLabel descripcion2) {
		Descripcion2 = descripcion2;
	}

	public JLabel getGif() {
		return gif;
	}

	public void setGif(JLabel gif) {
		this.gif = gif;
	}

	public JLabel getLportada() {
		return Lportada;
	}

	public void setLportada(JLabel lportada) {
		Lportada = lportada;
	}

	public Font getFuente() {
		return fuente;
	}

	public void setFuente(Font fuente) {
		this.fuente = fuente;
	}

	public Font getFuente1() {
		return fuente1;
	}

	public void setFuente1(Font fuente1) {
		this.fuente1 = fuente1;
	}
	
	
}
