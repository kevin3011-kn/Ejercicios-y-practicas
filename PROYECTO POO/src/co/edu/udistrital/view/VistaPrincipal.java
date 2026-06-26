package co.edu.udistrital.view;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class VistaPrincipal extends JFrame{

	private PanelPrincipal pp;
	private PanelCompras pc;
	private PanelRegistro pr;
	private PanelIniciarSesion pis;
	private PanelHorario ph;
	private PanelAnadirPersona pap;
	

	
	public VistaPrincipal() {
		setTitle("Tienda Virtual");
		setSize(1200, 700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setBackground(new Color(253, 119, 253));
		getContentPane().setLayout(null);
		setIconImage(new ImageIcon(getClass().getResource("/imagenes/iconoproyecto.png")).getImage());
		
		inicializarComponentes();
		
		setResizable(true);
		setLocationRelativeTo(null);	
		setVisible(true);
	}
public void inicializarComponentes() {
		
		pp = new PanelPrincipal();
		pp.setBounds(0,0,1200,700);
		getContentPane().add(pp);
		
		pr = new PanelRegistro();
		pr.setBounds(0,0,1200,700);
		getContentPane().add(pr);
		
		pis= new PanelIniciarSesion();
		pis.setBounds(0,0,1200,700);
		getContentPane().add(pis);
		
		pc = new PanelCompras();
		pc.setBounds(0,0,1200,700);
		getContentPane().add(pc);
		
		ph= new PanelHorario();
		ph.setBounds(0,0,1200,700);
		getContentPane().add(ph);
		
		pap=new PanelAnadirPersona();
		pap.setBounds(0,0,1200,700);
		getContentPane().add(pap);
		
	}
public PanelPrincipal getPp() {
	return pp;
}
public void setPp(PanelPrincipal pp) {
	this.pp = pp;
}
public PanelCompras getPc() {
	return pc;
}
public void setPc(PanelCompras pc) {
	this.pc = pc;
}
public PanelRegistro getPr() {
	return pr;
}
public void setPr(PanelRegistro pr) {
	this.pr = pr;
}
public PanelIniciarSesion getPis() {
	return pis;
}
public void setPis(PanelIniciarSesion pis) {
	this.pis = pis;
}
public PanelHorario getPh() {
	return ph;
}
public void setPh(PanelHorario ph) {
	this.ph = ph;
}
public PanelAnadirPersona getPap() {
	return pap;
}
public void setPap(PanelAnadirPersona pap) {
	this.pap = pap;
}


	
}

