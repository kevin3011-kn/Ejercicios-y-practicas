package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;


public class PanelHorario extends JPanel{
	
	private JLabel anuncio;
	private JLabel lunes;
	private JLabel martes;
	private JLabel miercoles;
	private JLabel jueves;
	private JLabel viernes;
	private JLabel sabado;
	private JLabel domingo;
	private JLabel Lportada;
	
	
	private JButton Confirmar;
	
	private JCheckBox lunes1;
	private JCheckBox lunes2;
	private JCheckBox lunes3;
	private JCheckBox lunes4;
	private JCheckBox lunes5;
	private JCheckBox lunes6;
	private JCheckBox lunes7;
	
	private JCheckBox martes1;
	private JCheckBox martes2;
	private JCheckBox martes3;
	private JCheckBox martes4;
	private JCheckBox martes5;
	private JCheckBox martes6;
	private JCheckBox martes7;

	private JCheckBox miercoles1;
	private JCheckBox miercoles2;
	private JCheckBox miercoles3;
	private JCheckBox miercoles4;
	private JCheckBox miercoles5;
	private JCheckBox miercoles6;
	private JCheckBox miercoles7;

	private JCheckBox jueves1;
	private JCheckBox jueves2;
	private JCheckBox jueves3;
	private JCheckBox jueves4;
	private JCheckBox jueves5;
	private JCheckBox jueves6;
	private JCheckBox jueves7;

	private JCheckBox viernes1;
	private JCheckBox viernes2;
	private JCheckBox viernes3;
	private JCheckBox viernes4;
	private JCheckBox viernes5;
	private JCheckBox viernes6;
	private JCheckBox viernes7;

	private JCheckBox sabado1;
	private JCheckBox sabado2;
	private JCheckBox sabado3;
	private JCheckBox sabado4;
	private JCheckBox sabado5;
	private JCheckBox sabado6;
	private JCheckBox sabado7;

	private JCheckBox domingo1;
	private JCheckBox domingo2;
	private JCheckBox domingo3;
	private JCheckBox domingo4;
	private JCheckBox domingo5;
	private JCheckBox domingo6;
	private JCheckBox domingo7;

	Font fuenteTitulo=  new Font ("Tahoma", Font.PLAIN,20);

	public PanelHorario () {
		
		setLayout(null);
		setBackground(Color.WHITE);
		setBorder(new TitledBorder("Modulo Principal"));
		inicializarComponentes();
		setVisible(false);
	}
	
	public void inicializarComponentes() {
		
		anuncio = new JLabel (" Que dias vas a comprar");
		anuncio.setBounds(50, 50, 300, 40);
		anuncio.setFont(new Font("arial", Font.BOLD,18));
		add(anuncio);
		
		lunes = new JLabel("Lunes");
		lunes.setBounds(100,100, 100, 30);
		lunes.setForeground(Color.blue);
		lunes.setFont(fuenteTitulo);
		add( lunes);
		
		
		martes = new JLabel("Martes");
	    martes.setBounds(250,100, 100, 30);
	    martes.setForeground(Color.blue);
		martes.setFont(fuenteTitulo);
		add( martes);
		
		miercoles = new JLabel("miercoles");
		miercoles.setBounds(400,100, 100, 30);
		miercoles.setForeground(Color.blue);
		miercoles.setFont(fuenteTitulo);
		add( miercoles);
		
		jueves = new JLabel("jueves");
		jueves.setBounds(550,100, 100, 30);
		jueves.setForeground(Color.blue);
		jueves.setFont(fuenteTitulo);
		add( jueves);
		
		viernes = new JLabel("viernes");
		viernes.setBounds(700,100, 100, 30);
		viernes.setForeground(Color.blue);
		viernes.setFont(fuenteTitulo);
		add( viernes);
		
		sabado = new JLabel("sabado");
		sabado.setBounds(850,100, 100, 30);
		sabado.setForeground(Color.blue);
		sabado.setFont(fuenteTitulo);
		add( sabado);
		
		domingo = new JLabel("domingo");
		domingo.setBounds(1000,100, 100, 30);
		domingo.setForeground(Color.blue);
		domingo.setFont(fuenteTitulo);
		add( domingo);
		
		lunes1 = new JCheckBox("08:00 - 10:00");
		lunes1.setBounds(100, 150, 100, 30);
		lunes1.addChangeListener(null);
		add(lunes1);
		
		lunes2 = new JCheckBox("10:00 - 12:00");
		lunes2.setBounds(100, 200, 100, 30);
		lunes2.addChangeListener(null);
		add(lunes2);
		
		lunes3 = new JCheckBox("12:00 - 14:00");
		lunes3.setBounds(100, 250, 100, 30);
		lunes3.addChangeListener(null);
		add(lunes3);
		
		lunes4 = new JCheckBox("14:00 - 16:00");
		lunes4.setBounds(100, 300, 100, 30);
		lunes4.addChangeListener(null);
		add(lunes4);
		
		lunes5 = new JCheckBox("16:00 - 18:00");
		lunes5.setBounds(100, 350, 100, 30);
		lunes5.addChangeListener(null);
		add(lunes5);
		
		lunes6 = new JCheckBox("18:00 - 20:00");
		lunes6.setBounds(100, 400, 100, 30);
		lunes6.addChangeListener(null);
		add(lunes6);
		
		lunes7 = new JCheckBox("20:00 - 22:00");
		lunes7.setBounds(100, 450, 100, 30);
		lunes7.addChangeListener(null);
		add(lunes7);
		
		
		martes1 = new JCheckBox("08:00 - 10:00");
		martes1.setBounds(250, 150, 100, 30);
		martes1.addChangeListener(null);
		add(martes1);
		
		martes2 = new JCheckBox("10:00 - 12:00");
		martes2.setBounds(250, 200, 100, 30);
		martes2.addChangeListener(null);
		add(martes2);
		
		martes3 = new JCheckBox("12:00 - 14:00");
		martes3.setBounds(250, 250, 100, 30);
		martes3.addChangeListener(null);
		add(martes3);
		
		martes4 = new JCheckBox("14:00 - 16:00");
		martes4.setBounds(250, 300, 100, 30);
		martes4.addChangeListener(null);
		add(martes4);
		
		martes5 = new JCheckBox("16:00 - 18:00");
		martes5.setBounds(250, 350, 100, 30);
		martes5.addChangeListener(null);
		add(martes5);
		
		martes6 = new JCheckBox("18:00 - 20:00");
		martes6.setBounds(250, 400, 100, 30);
		martes6.addChangeListener(null);
		add(martes6);
		
		martes7 = new JCheckBox("20:00 - 22:00");
		martes7.setBounds(250, 450, 100, 30);
		martes7.addChangeListener(null);
		add(martes7);
		
		//miercoles
		
		miercoles1 = new JCheckBox("08:00 - 10:00");
		miercoles1.setBounds(400, 150, 100, 30);
		miercoles1.addChangeListener(null);
		add(miercoles1);
		
		miercoles2 = new JCheckBox("10:00 - 12:00");
		miercoles2.setBounds(400, 200, 100, 30);
		miercoles2.addChangeListener(null);
		add(miercoles2);
		
		miercoles3 = new JCheckBox("12:00 - 14:00");
		miercoles3.setBounds(400, 250, 100, 30);
		miercoles3.addChangeListener(null);
		add(miercoles3);
		
		miercoles4 = new JCheckBox("14:00 - 16:00");
		miercoles4.setBounds(400, 300, 100, 30);
		miercoles4.addChangeListener(null);
		add(miercoles4);
		
		miercoles5 = new JCheckBox("16:00 - 18:00");
		miercoles5.setBounds(400, 350, 100, 30);
		miercoles5.addChangeListener(null);
		add(miercoles5);
		
		miercoles6 = new JCheckBox("18:00 - 20:00");
		miercoles6.setBounds(400, 400, 100, 30);
		miercoles6.addChangeListener(null);
		add(miercoles6);
		
		miercoles7 = new JCheckBox("20:00 - 22:00");
		miercoles7.setBounds(400, 450, 100, 30);
		miercoles7.addChangeListener(null);
		add(miercoles7);
		
		//jueves
		
		jueves1= new JCheckBox("08:00 - 10:00");
		jueves1.setBounds(550, 150, 100, 30);//550,100, 100, 30
		jueves1.addChangeListener(null);
		add(jueves1);
		
		jueves2 = new JCheckBox("10:00 - 12:00");
		jueves2.setBounds(550, 200, 100, 30);
		jueves2.addChangeListener(null);
		add(jueves2);
		
		jueves3 = new JCheckBox("12:00 - 14:00");
		jueves3.setBounds(550, 250, 100, 30);
		jueves3.addChangeListener(null);
		add(jueves3);
		
		jueves4 = new JCheckBox("14:00 - 16:00");
		jueves4.setBounds(550, 300, 100, 30);
		jueves4.addChangeListener(null);
		add(jueves4);
		
		jueves5 = new JCheckBox("16:00 - 18:00");
		jueves5.setBounds(550, 350, 100, 30);
		jueves5.addChangeListener(null);
		add(jueves5);
		
		jueves6 = new JCheckBox("18:00 - 20:00");
		jueves6.setBounds(550, 400, 100, 30);
		jueves6.addChangeListener(null);
		add(jueves6);
		
		jueves7 = new JCheckBox("20:00 - 22:00");
		jueves7.setBounds(550, 450, 100, 30);
		jueves7.addChangeListener(null);
		add(jueves7);
		
		//viernes
		
		viernes1 = new JCheckBox("08:00 - 10:00");
		viernes1.setBounds(700, 150, 100, 30);
		viernes1.addChangeListener(null);
		add(viernes1);
		
		viernes2 = new JCheckBox("10:00 - 12:00");
		viernes2.setBounds(700, 200, 100, 30);
		viernes2.addChangeListener(null);
		add(viernes2);
		
		viernes3 = new JCheckBox("12:00 - 14:00");
		viernes3.setBounds(700, 250, 100, 30);
		viernes3.addChangeListener(null);
		add(viernes3);
		
		viernes4 = new JCheckBox("14:00 - 16:00");
		viernes4.setBounds(700, 300, 100, 30);
		viernes4.addChangeListener(null);
		add(viernes4);
		
		viernes5 = new JCheckBox("16:00 - 18:00");
		viernes5.setBounds(700, 350, 100, 30);
		viernes5.addChangeListener(null);
		add(viernes5);
		
		viernes6 = new JCheckBox("18:00 - 20:00");
		viernes6.setBounds(700, 400, 100, 30);
		viernes6.addChangeListener(null);
		add(viernes6);
		
		viernes7 = new JCheckBox("20:00 - 22:00");
		viernes7.setBounds(700, 450, 100, 30);
		viernes7.addChangeListener(null);
		add(viernes7);
		
		//sabado
		
		sabado1 = new JCheckBox("08:00 - 10:00");
		sabado1.setBounds(850, 150, 100, 30);
		sabado1.addChangeListener(null);
		add(sabado1);
		
		sabado2 = new JCheckBox("10:00 - 12:00");
		sabado2.setBounds(850, 200, 100, 30);
		sabado2.addChangeListener(null);
		add(sabado2);
		
		sabado3 = new JCheckBox("12:00 - 14:00");
		sabado3.setBounds(850, 250, 100, 30);
		sabado3.addChangeListener(null);
		add(sabado3);
		
		sabado4 = new JCheckBox("14:00 - 16:00");
		sabado4.setBounds(850, 300, 100, 30);
		sabado4.addChangeListener(null);
		add(sabado4);
		
		sabado5 = new JCheckBox("16:00 - 18:00");
		sabado5.setBounds(850, 350, 100, 30);
		sabado5.addChangeListener(null);
		add(sabado5);
		
		sabado6 = new JCheckBox("18:00 - 20:00");
		sabado6.setBounds(850, 400, 100, 30);
		sabado6.addChangeListener(null);
		add(sabado6);
		
		sabado7 = new JCheckBox("20:00 - 22:00");
		sabado7.setBounds(850, 450, 100, 30);
		sabado7.addChangeListener(null);
		add(sabado7);
		
		//domingo
		
		domingo1 = new JCheckBox("08:00 - 10:00");
		domingo1.setBounds(1000, 150, 100, 30);
		domingo1.addChangeListener(null);
		add(domingo1);
		
		domingo2 = new JCheckBox("10:00 - 12:00");
		domingo2.setBounds(1000, 200, 100, 30);
		domingo2.addChangeListener(null);
		add(domingo2);
		
		domingo3 = new JCheckBox("12:00 - 14:00");
		domingo3.setBounds(1000, 250, 100, 30);
		domingo3.addChangeListener(null);
		add(domingo3);
		
		domingo4 = new JCheckBox("14:00 - 16:00");
		domingo4.setBounds(1000, 300, 100, 30);
		domingo4.addChangeListener(null);
		add(domingo4);
		
		domingo5 = new JCheckBox("16:00 - 18:00");
		domingo5.setBounds(1000, 350, 100, 30);
		domingo5.addChangeListener(null);
		add(domingo5);
		
		domingo6 = new JCheckBox("18:00 - 20:00");
		domingo6.setBounds(1000, 400, 100, 30);
		domingo6.addChangeListener(null);
		add(domingo6);
		
		domingo7 = new JCheckBox("20:00 - 22:00");
		domingo7.setBounds(1000, 450, 100, 30);
		domingo7.addChangeListener(null);
		add(domingo7);
		
		Confirmar = new JButton("Confirmar");
		Confirmar.setBounds(900, 550, 130, 40);
		Confirmar.setForeground(Color.black);
		Confirmar.setBackground(Color.red);
		Confirmar.setBorder(null);
		Confirmar.setActionCommand("VALIDAR4");
		add(Confirmar);
		
		ImageIcon portada = new ImageIcon ("src\\imagenes\\portada2.jpg");
		ImageIcon logo = new ImageIcon(portada.getImage().getScaledInstance(1200,700,Image.SCALE_AREA_AVERAGING)); 
		Lportada = new JLabel(logo);
		Lportada.setBounds(0,0,1200,700);
		add(Lportada);
		
		 
	}

	public JLabel getAnuncio() {
		return anuncio;
	}

	public void setAnuncio(JLabel anuncio) {
		this.anuncio = anuncio;
	}

	public JLabel getLunes() {
		return lunes;
	}

	public void setLunes(JLabel lunes) {
		this.lunes = lunes;
	}

	public JLabel getMartes() {
		return martes;
	}

	public void setMartes(JLabel martes) {
		this.martes = martes;
	}

	public JLabel getMiercoles() {
		return miercoles;
	}

	public void setMiercoles(JLabel miercoles) {
		this.miercoles = miercoles;
	}

	public JLabel getJueves() {
		return jueves;
	}

	public void setJueves(JLabel jueves) {
		this.jueves = jueves;
	}

	public JLabel getViernes() {
		return viernes;
	}

	public void setViernes(JLabel viernes) {
		this.viernes = viernes;
	}

	public JLabel getSabado() {
		return sabado;
	}

	public void setSabado(JLabel sabado) {
		this.sabado = sabado;
	}

	public JLabel getDomingo() {
		return domingo;
	}

	public void setDomingo(JLabel domingo) {
		this.domingo = domingo;
	}

	public JLabel getLportada() {
		return Lportada;
	}

	public void setLportada(JLabel lportada) {
		Lportada = lportada;
	}

	public JButton getConfirmar() {
		return Confirmar;
	}

	public void setConfirmar(JButton confirmar) {
		Confirmar = confirmar;
	}

	public JCheckBox getLunes1() {
		return lunes1;
	}

	public void setLunes1(JCheckBox lunes1) {
		this.lunes1 = lunes1;
	}

	public JCheckBox getLunes2() {
		return lunes2;
	}

	public void setLunes2(JCheckBox lunes2) {
		this.lunes2 = lunes2;
	}

	public JCheckBox getLunes3() {
		return lunes3;
	}

	public void setLunes3(JCheckBox lunes3) {
		this.lunes3 = lunes3;
	}

	public JCheckBox getLunes4() {
		return lunes4;
	}

	public void setLunes4(JCheckBox lunes4) {
		this.lunes4 = lunes4;
	}

	public JCheckBox getLunes5() {
		return lunes5;
	}

	public void setLunes5(JCheckBox lunes5) {
		this.lunes5 = lunes5;
	}

	public JCheckBox getLunes6() {
		return lunes6;
	}

	public void setLunes6(JCheckBox lunes6) {
		this.lunes6 = lunes6;
	}

	public JCheckBox getLunes7() {
		return lunes7;
	}

	public void setLunes7(JCheckBox lunes7) {
		this.lunes7 = lunes7;
	}

	public JCheckBox getMartes1() {
		return martes1;
	}

	public void setMartes1(JCheckBox martes1) {
		this.martes1 = martes1;
	}

	public JCheckBox getMartes2() {
		return martes2;
	}

	public void setMartes2(JCheckBox martes2) {
		this.martes2 = martes2;
	}

	public JCheckBox getMartes3() {
		return martes3;
	}

	public void setMartes3(JCheckBox martes3) {
		this.martes3 = martes3;
	}

	public JCheckBox getMartes4() {
		return martes4;
	}

	public void setMartes4(JCheckBox martes4) {
		this.martes4 = martes4;
	}

	public JCheckBox getMartes5() {
		return martes5;
	}

	public void setMartes5(JCheckBox martes5) {
		this.martes5 = martes5;
	}

	public JCheckBox getMartes6() {
		return martes6;
	}

	public void setMartes6(JCheckBox martes6) {
		this.martes6 = martes6;
	}

	public JCheckBox getMartes7() {
		return martes7;
	}

	public void setMartes7(JCheckBox martes7) {
		this.martes7 = martes7;
	}

	public JCheckBox getMiercoles1() {
		return miercoles1;
	}

	public void setMiercoles1(JCheckBox miercoles1) {
		this.miercoles1 = miercoles1;
	}

	public JCheckBox getMiercoles2() {
		return miercoles2;
	}

	public void setMiercoles2(JCheckBox miercoles2) {
		this.miercoles2 = miercoles2;
	}

	public JCheckBox getMiercoles3() {
		return miercoles3;
	}

	public void setMiercoles3(JCheckBox miercoles3) {
		this.miercoles3 = miercoles3;
	}

	public JCheckBox getMiercoles4() {
		return miercoles4;
	}

	public void setMiercoles4(JCheckBox miercoles4) {
		this.miercoles4 = miercoles4;
	}

	public JCheckBox getMiercoles5() {
		return miercoles5;
	}

	public void setMiercoles5(JCheckBox miercoles5) {
		this.miercoles5 = miercoles5;
	}

	public JCheckBox getMiercoles6() {
		return miercoles6;
	}

	public void setMiercoles6(JCheckBox miercoles6) {
		this.miercoles6 = miercoles6;
	}

	public JCheckBox getMiercoles7() {
		return miercoles7;
	}

	public void setMiercoles7(JCheckBox miercoles7) {
		this.miercoles7 = miercoles7;
	}

	public JCheckBox getJueves1() {
		return jueves1;
	}

	public void setJueves1(JCheckBox jueves1) {
		this.jueves1 = jueves1;
	}

	public JCheckBox getJueves2() {
		return jueves2;
	}

	public void setJueves2(JCheckBox jueves2) {
		this.jueves2 = jueves2;
	}

	public JCheckBox getJueves3() {
		return jueves3;
	}

	public void setJueves3(JCheckBox jueves3) {
		this.jueves3 = jueves3;
	}

	public JCheckBox getJueves4() {
		return jueves4;
	}

	public void setJueves4(JCheckBox jueves4) {
		this.jueves4 = jueves4;
	}

	public JCheckBox getJueves5() {
		return jueves5;
	}

	public void setJueves5(JCheckBox jueves5) {
		this.jueves5 = jueves5;
	}

	public JCheckBox getJueves6() {
		return jueves6;
	}

	public void setJueves6(JCheckBox jueves6) {
		this.jueves6 = jueves6;
	}

	public JCheckBox getJueves7() {
		return jueves7;
	}

	public void setJueves7(JCheckBox jueves7) {
		this.jueves7 = jueves7;
	}

	public JCheckBox getViernes1() {
		return viernes1;
	}

	public void setViernes1(JCheckBox viernes1) {
		this.viernes1 = viernes1;
	}

	public JCheckBox getViernes2() {
		return viernes2;
	}

	public void setViernes2(JCheckBox viernes2) {
		this.viernes2 = viernes2;
	}

	public JCheckBox getViernes3() {
		return viernes3;
	}

	public void setViernes3(JCheckBox viernes3) {
		this.viernes3 = viernes3;
	}

	public JCheckBox getViernes4() {
		return viernes4;
	}

	public void setViernes4(JCheckBox viernes4) {
		this.viernes4 = viernes4;
	}

	public JCheckBox getViernes5() {
		return viernes5;
	}

	public void setViernes5(JCheckBox viernes5) {
		this.viernes5 = viernes5;
	}

	public JCheckBox getViernes6() {
		return viernes6;
	}

	public void setViernes6(JCheckBox viernes6) {
		this.viernes6 = viernes6;
	}

	public JCheckBox getViernes7() {
		return viernes7;
	}

	public void setViernes7(JCheckBox viernes7) {
		this.viernes7 = viernes7;
	}

	public JCheckBox getSabado1() {
		return sabado1;
	}

	public void setSabado1(JCheckBox sabado1) {
		this.sabado1 = sabado1;
	}

	public JCheckBox getSabado2() {
		return sabado2;
	}

	public void setSabado2(JCheckBox sabado2) {
		this.sabado2 = sabado2;
	}

	public JCheckBox getSabado3() {
		return sabado3;
	}

	public void setSabado3(JCheckBox sabado3) {
		this.sabado3 = sabado3;
	}

	public JCheckBox getSabado4() {
		return sabado4;
	}

	public void setSabado4(JCheckBox sabado4) {
		this.sabado4 = sabado4;
	}

	public JCheckBox getSabado5() {
		return sabado5;
	}

	public void setSabado5(JCheckBox sabado5) {
		this.sabado5 = sabado5;
	}

	public JCheckBox getSabado6() {
		return sabado6;
	}

	public void setSabado6(JCheckBox sabado6) {
		this.sabado6 = sabado6;
	}

	public JCheckBox getSabado7() {
		return sabado7;
	}

	public void setSabado7(JCheckBox sabado7) {
		this.sabado7 = sabado7;
	}

	public JCheckBox getDomingo1() {
		return domingo1;
	}

	public void setDomingo1(JCheckBox domingo1) {
		this.domingo1 = domingo1;
	}

	public JCheckBox getDomingo2() {
		return domingo2;
	}

	public void setDomingo2(JCheckBox domingo2) {
		this.domingo2 = domingo2;
	}

	public JCheckBox getDomingo3() {
		return domingo3;
	}

	public void setDomingo3(JCheckBox domingo3) {
		this.domingo3 = domingo3;
	}

	public JCheckBox getDomingo4() {
		return domingo4;
	}

	public void setDomingo4(JCheckBox domingo4) {
		this.domingo4 = domingo4;
	}

	public JCheckBox getDomingo5() {
		return domingo5;
	}

	public void setDomingo5(JCheckBox domingo5) {
		this.domingo5 = domingo5;
	}

	public JCheckBox getDomingo6() {
		return domingo6;
	}

	public void setDomingo6(JCheckBox domingo6) {
		this.domingo6 = domingo6;
	}

	public JCheckBox getDomingo7() {
		return domingo7;
	}

	public void setDomingo7(JCheckBox domingo7) {
		this.domingo7 = domingo7;
	}

	public Font getFuenteTitulo() {
		return fuenteTitulo;
	}

	public void setFuenteTitulo(Font fuenteTitulo) {
		this.fuenteTitulo = fuenteTitulo;
	}
	
	

}