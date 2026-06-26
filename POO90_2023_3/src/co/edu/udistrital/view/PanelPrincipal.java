package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PanelPrincipal extends JPanel {
	
	private JLabel etitulo;
	private JLabel enumero;
	private JLabel eresultado;
	private JLabel emostrar;
	private JButton botonvalidar;
	private JTextField campo_numero;
	
	public PanelPrincipal() {
		
		setLayout(null);
		inicializarComponentes();
		setVisible(true);
	}
	
	public void inicializarComponentes() {
		
		etitulo = new JLabel("PROGRAMA QUE DETERMINA SI UN NUMERO ES PAR O IMPAR");
		etitulo.setBounds(60,20,670,80);
		Font fuente = new Font("arial",Font.BOLD,20);
		etitulo.setFont(fuente);
		etitulo.setForeground(Color.blue);
		add(etitulo);
		
		enumero = new JLabel("Ingrese numero entero");
		enumero.setBounds(100,200,200,30);
		enumero.setForeground(Color.black);
		add(enumero);
		
		eresultado = new JLabel("Resultado");
		eresultado.setBounds(100,300,200,30);
		eresultado.setForeground(Color.black);
		add(eresultado);
		
		emostrar = new JLabel("");
		emostrar.setBounds(100,350,200,30);
		add(emostrar);
		
		
		campo_numero = new JTextField();
		campo_numero.setBounds(300,200,100,30);
		add(campo_numero);
		
		
		botonvalidar = new JButton("Validar");
		botonvalidar.setBounds(480,200,100,30);
		botonvalidar.setForeground(Color.white);
		botonvalidar.setBackground(Color.black);
		botonvalidar.setActionCommand("Validar");
		add(botonvalidar);
		
			
	}

	public JLabel getEtitulo() {
		return etitulo;
	}

	public void setEtitulo(JLabel etitulo) {
		this.etitulo = etitulo;
	}

	public JLabel getEnumero() {
		return enumero;
	}

	public void setEnumero(JLabel enumero) {
		this.enumero = enumero;
	}

	public JLabel getEresultado() {
		return eresultado;
	}

	public void setEresultado(JLabel eresultado) {
		this.eresultado = eresultado;
	}

	public JLabel getEmostrar() {
		return emostrar;
	}

	public void setEmostrar(JLabel emostrar) {
		this.emostrar = emostrar;
	}

	public JButton getBotonvalidar() {
		return botonvalidar;
	}

	public void setBotonvalidar(JButton botonvalidar) {
		this.botonvalidar = botonvalidar;
	}

	public JTextField getCampo_numero() {
		return campo_numero;
	}

	public void setCampo_numero(JTextField campo_numero) {
		this.campo_numero = campo_numero;
	}
	
	

}
