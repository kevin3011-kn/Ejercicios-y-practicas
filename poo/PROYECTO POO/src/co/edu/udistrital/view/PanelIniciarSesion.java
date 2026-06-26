package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class PanelIniciarSesion extends JPanel{

	private JLabel Titulo;
	private JLabel usuario1;
	private JTextField usuario;
	private JLabel Contraseña;
	private JPasswordField Contraseña1;
	private JButton continuar;
	private JButton atras;
	private JLabel nota;
	private JLabel Lportada;
	
	Font fuenteTitulo=  new Font ("Tahoma", Font.PLAIN,28);


	public PanelIniciarSesion() {
		
		setLayout(null);
		setBackground(Color.WHITE);
		setBorder(new TitledBorder("Modulo Principal"));
		inicializarComponentes();
		setVisible(false);
	}
	
	public void inicializarComponentes() {
		
		Titulo = new JLabel("Iniciar Sesión");
		Titulo.setBounds(100, 45, 400, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		usuario1 = new JLabel("Nombre de Usuario:  ");
		usuario1.setBounds(100,120, 180, 30);
		usuario1.setForeground(Color.black);
		usuario1.setFont(new Font("arial",Font.BOLD,15));
		add(usuario1);
		
		usuario = new JTextField();
		usuario.setBounds(100, 160, 280, 30);
		usuario.setForeground(Color.black);
		add(usuario);
		
		Contraseña = new JLabel("Contraseña:  ");
		Contraseña.setBounds(100,200, 180, 30);
		Contraseña.setForeground(Color.black);
		Contraseña.setFont(new Font("arial",Font.BOLD,15));
		add(Contraseña);
		
		Contraseña1 = new JPasswordField();
		Contraseña1.setBounds(100, 240, 280, 30);
		Contraseña1.setForeground(Color.black);
		add(Contraseña1);
		
		continuar = new JButton("Continuar");
		continuar.setBounds(180, 300, 120, 40);
		continuar.setForeground(Color.black);
		continuar.setBackground(Color.red);
		continuar.setBorder(null);
		continuar.setActionCommand("validar");
		add(continuar);
		
		atras = new JButton("atras");
		atras.setBounds(350, 300, 120, 40);
		atras.setForeground(Color.black);
		atras.setBackground(Color.red);
		atras.setBorder(null);
		atras.setActionCommand("validarAtras");
		add(atras);
		
		nota = new JLabel("");
		nota.setBounds(700, 45, 400, 30);
		nota.setForeground(Color.white);
		nota.setFont(new Font("arial",Font.BOLD,18));
		add(nota);
		
		ImageIcon portada = new ImageIcon ("src\\imagenes\\portada2.jpg");
		ImageIcon logo = new ImageIcon(portada.getImage().getScaledInstance(1200,700,Image.SCALE_AREA_AVERAGING)); 
		Lportada = new JLabel(logo);
		Lportada.setBounds(0,0,1200,700);
		add(Lportada);
	}

	
	
	public JButton getAtras() {
		return atras;
	}

	public void setAtras(JButton atras) {
		this.atras = atras;
	}

	public JLabel getTitulo() {
		return Titulo;
	}

	public void setTitulo(JLabel titulo) {
		Titulo = titulo;
	}

	public JLabel getUsuario1() {
		return usuario1;
	}

	public void setUsuario1(JLabel usuario1) {
		this.usuario1 = usuario1;
	}

	public JTextField getUsuario() {
		return usuario;
	}

	public void setUsuario(JTextField usuario) {
		this.usuario = usuario;
	}

	public JLabel getContraseña() {
		return Contraseña;
	}

	public void setContraseña(JLabel contraseña) {
		Contraseña = contraseña;
	}

	public JPasswordField getContraseña1() {
		return Contraseña1;
	}

	public void setContraseña1(JPasswordField contraseña1) {
		Contraseña1 = contraseña1;
	}

	public JButton getContinuar() {
		return continuar;
	}

	public void setContinuar(JButton continuar) {
		this.continuar = continuar;
	}

	public JLabel getNota() {
		return nota;
	}

	public void setNota(JLabel nota) {
		this.nota = nota;
	}

	public JLabel getLportada() {
		return Lportada;
	}

	public void setLportada(JLabel lportada) {
		Lportada = lportada;
	}

	public Font getFuenteTitulo() {
		return fuenteTitulo;
	}

	public void setFuenteTitulo(Font fuenteTitulo) {
		this.fuenteTitulo = fuenteTitulo;
	}
	
	
}
