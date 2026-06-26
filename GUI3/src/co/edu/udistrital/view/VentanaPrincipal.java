package co.edu.udistrital.view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JFrame;

public class VentanaPrincipal extends JFrame{

	private PanelDatos pd;
	private PanelInformacion pi;
	private PanelImagen pim;
	
	public VentanaPrincipal() {
		setTitle("Buscador de Personas");
		setSize(800, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setBackground(new Color(253, 119, 253));
		getContentPane().setLayout(new BorderLayout(10, 10));
		
		inicializarComponentes();
		
		setResizable(true);
		setLocationRelativeTo(null);	
		setVisible(true);
	}
	
	public void inicializarComponentes() {
		
		pd = new PanelDatos();
		getContentPane().add(pd, BorderLayout.NORTH);
		
		pi = new PanelInformacion();
		getContentPane().add(pi, BorderLayout.WEST);
		
		pim = new PanelImagen();
		getContentPane().add(pim, BorderLayout.CENTER);
		
	}

	public PanelDatos getPd() {
		return pd;
	}

	public void setPd(PanelDatos pd) {
		this.pd = pd;
	}

	public PanelInformacion getPi() {
		return pi;
	}

	public void setPi(PanelInformacion pi) {
		this.pi = pi;
	}

	public PanelImagen getPim() {
		return pim;
	}

	public void setPim(PanelImagen pim) {
		this.pim = pim;
	}	
	
}









