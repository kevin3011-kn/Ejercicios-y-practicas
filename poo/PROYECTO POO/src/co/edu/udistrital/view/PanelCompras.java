package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;

public class PanelCompras extends JPanel{
	
	private JLabel Titulo;
	private JLabel totalCompra;
	private JLabel Lportada;
	private JCheckBox vegetales;
	private JCheckBox frutas;
	private JCheckBox lacteos;
	private JCheckBox enlatados;
	private JCheckBox limpieza;
	private JCheckBox especias;
	private JCheckBox grano;
	
	private JButton comprar;
	private JButton cerrarSesion;
	
	
	Font fuenteTitulo=  new Font ("Tahoma", Font.PLAIN,20);

	
	public PanelCompras() {
		setLayout(null);
		setBackground(Color.WHITE);
		setBorder(new TitledBorder("Modulo Compras"));
		inicializarComponentes();
		
		setVisible(false);
	}
	
	public void inicializarComponentes() {
		
		comprar = new JButton("Comprar");
		comprar.setBounds(535, 120, 150, 30);
		comprar.setForeground(Color.black);
		comprar.setBackground(Color.red);
		comprar.setBorder(null);
		comprar.setActionCommand("validar");
		add(comprar);
		
		cerrarSesion = new JButton("Cerrar sesión");
		cerrarSesion.setBounds(535, 600, 150, 50);
		cerrarSesion.setForeground(Color.black);
		cerrarSesion.setBackground(Color.red);
		cerrarSesion.setBorder(null);
		cerrarSesion.setActionCommand("Cerrar");
		add(cerrarSesion);
		
		totalCompra = new JLabel("Total");
		totalCompra.setBounds(580, 180, 150, 20);
		totalCompra.setForeground(Color.blue);
		totalCompra.setFont(fuenteTitulo);
		add(totalCompra);
		
		Titulo = new JLabel("Vegetales");
		Titulo.setBounds(30, 80, 150, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		vegetales = new JCheckBox("zanahoria - $1.700");
		vegetales.setBounds(30, 120, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		vegetales = new JCheckBox("Papas - $2.000 ");
		vegetales.setBounds(30, 150, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		vegetales = new JCheckBox("Tomates - $1.600");
		vegetales.setBounds(30, 180, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		vegetales = new JCheckBox("Cebolla - $3.500");
		vegetales.setBounds(30, 210, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		vegetales = new JCheckBox("Ajo - $800");
		vegetales.setBounds(30, 240, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		vegetales = new JCheckBox("Brocoli - $2.300");
		vegetales.setBounds(30, 270, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		vegetales = new JCheckBox("Calabacin - $3.000");
		vegetales.setBounds(30, 300, 130, 20);
		vegetales.addChangeListener(null);
		add(vegetales);
		
		
		Titulo = new JLabel("Frutas");
		Titulo.setBounds(200, 80, 150, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		frutas = new JCheckBox("Mora(lbr - $6.000");
		frutas.setBounds(200, 120, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		frutas = new JCheckBox("Sandia - $3.000");
		frutas.setBounds(200, 150, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		frutas = new JCheckBox("Mango - $2.500");
		frutas.setBounds(200, 180, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		frutas = new JCheckBox("Guineo - $6.000");
		frutas.setBounds(200, 210, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		frutas = new JCheckBox("Piña - $5.000");
		frutas.setBounds(200, 240, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		frutas = new JCheckBox("Lulo - $4.200");
		frutas.setBounds(200, 270, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		frutas = new JCheckBox("Guanabana - $3.800");
		frutas.setBounds(200, 300, 130, 20);
		frutas.addChangeListener(null);
		add(frutas);
		
		
		Titulo = new JLabel("Lacteos");
		Titulo.setBounds(370, 80, 150, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		lacteos = new JCheckBox("Queso - $ 9.000");
		lacteos.setBounds(370, 120, 130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Leche - $7.000");
		lacteos.setBounds(370, 150, 130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Yogur - $12.000");
		lacteos.setBounds(370, 180, 130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Kumis - $15.000");
		lacteos.setBounds(370, 210, 130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Mantequilla - $7.000");
		lacteos.setBounds(370, 210, 130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Suero - $12.000");
		lacteos.setBounds(370, 240,130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Cuajada - $10.000");
		lacteos.setBounds(370, 270,130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		lacteos = new JCheckBox("Kefir -$12.000");
		lacteos.setBounds(370, 300,130, 20);
		lacteos.addChangeListener(null);
		add(lacteos);
		
		Titulo = new JLabel("Enlatados");
		Titulo.setBounds(710, 80, 200, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		enlatados = new JCheckBox("Atún - $4.000");
		enlatados.setBounds(710, 120, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
		enlatados = new JCheckBox("Sardinas - $10.000");
		enlatados.setBounds(710, 150, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
		enlatados = new JCheckBox("Maiz - $14.000");
		enlatados.setBounds(710, 180, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
		enlatados = new JCheckBox("Salchichas - $14.250");
		enlatados.setBounds(710, 210, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
		enlatados = new JCheckBox("Frijoles - $13.000");
		enlatados.setBounds(710, 240, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
		enlatados = new JCheckBox("Duraznos - $10.000");
		enlatados.setBounds(710, 270, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
		enlatados = new JCheckBox("Manzanas - $7.000");
		enlatados.setBounds(710, 300, 200, 20);
		enlatados.addChangeListener(null);
		add(enlatados);
		
	
		Titulo = new JLabel("Limpieza");
		Titulo.setBounds(970, 80, 200, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		limpieza = new JCheckBox("Blanquedor - $13.000");
		limpieza.setBounds(970, 120, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		limpieza = new JCheckBox("Desinfectante - $20.000");
		limpieza.setBounds(970, 150, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		limpieza = new JCheckBox("Detergentes - $13.000");
		limpieza.setBounds(970, 180, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		limpieza = new JCheckBox("Suavitel - $20.300");
		limpieza.setBounds(970, 210, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		limpieza = new JCheckBox("Jabón Ropa - $ 10.000");
		limpieza.setBounds(970, 240, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		limpieza = new JCheckBox("Jabón Liquido Loza - $12.000");
		limpieza.setBounds(970, 270, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		limpieza = new JCheckBox("Jabon Rey - $14.800");
		limpieza.setBounds(970, 300, 200, 20);
		limpieza.addChangeListener(null);
		add(limpieza);
		
		Titulo = new JLabel("Especias");
		Titulo.setBounds(700, 330, 150, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		especias = new JCheckBox("Laurel - $5.000");
		especias.setBounds(700, 360, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		especias = new JCheckBox("Pimienta - $6.000");
		especias.setBounds(700, 390, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		especias = new JCheckBox("Canela - $18.000");
		especias.setBounds(700, 420, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		especias = new JCheckBox("Anis - $5.000");
		especias.setBounds(700, 450, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		especias = new JCheckBox("Oregano - $7.000");
		especias.setBounds(700, 480, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		especias = new JCheckBox("Comino - $4.000");
		especias.setBounds(700, 510, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		especias = new JCheckBox("Ricostilla -$5.000");
		especias.setBounds(700, 540, 130, 20);
		especias.addChangeListener(null);
		add(especias);
		
		Titulo = new JLabel("Grano");
		Titulo.setBounds(30, 330, 150, 30);
		Titulo.setForeground(Color.blue);
		Titulo.setFont(fuenteTitulo);
		add(Titulo);
		
		grano = new JCheckBox("Lenteja -$3.000");
		grano.setBounds(30, 370, 130, 20);
		grano.addChangeListener(null);
		add(grano);
		
		grano = new JCheckBox("Arroz -$3.000");
		grano.setBounds(30, 400, 130, 20);
		grano.addChangeListener(null);
		add(grano);
		
		grano = new JCheckBox("Garbanzos -$3.000");
		grano.setBounds(30, 430, 130, 20);
		grano.addChangeListener(null);
		add(grano);
		
		grano = new JCheckBox("Avena -$3.000");
		grano.setBounds(30, 460, 130, 20);
		grano.addChangeListener(null);
		add(grano);
		
		grano = new JCheckBox("Quínoa -$3.000");
		grano.setBounds(30, 490, 130, 20);
		grano.addChangeListener(null);
		add(grano);
		
		grano = new JCheckBox("Maiz -$3.000");
		grano.setBounds(30, 520, 130, 20);
		grano.addChangeListener(null);
		add(grano);
		
		ImageIcon portada = new ImageIcon ("src\\imagenes\\portada2.jpg");
		ImageIcon logo = new ImageIcon(portada.getImage().getScaledInstance(1200,700,Image.SCALE_AREA_AVERAGING)); 
		Lportada = new JLabel(logo);
		Lportada.setBounds(0,0,1200,700);
		add(Lportada);
		
	
	
	}

	public JLabel getTitulo() {
		return Titulo;
	}

	public void setTitulo(JLabel titulo) {
		Titulo = titulo;
	}

	public JLabel getTotalCompra() {
		return totalCompra;
	}

	public void setTotalCompra(JLabel totalCompra) {
		this.totalCompra = totalCompra;
	}

	public JLabel getLportada() {
		return Lportada;
	}

	public void setLportada(JLabel lportada) {
		Lportada = lportada;
	}

	public JCheckBox getVegetales() {
		return vegetales;
	}

	public void setVegetales(JCheckBox vegetales) {
		this.vegetales = vegetales;
	}

	public JCheckBox getFrutas() {
		return frutas;
	}

	public void setFrutas(JCheckBox frutas) {
		this.frutas = frutas;
	}

	public JCheckBox getLacteos() {
		return lacteos;
	}

	public void setLacteos(JCheckBox lacteos) {
		this.lacteos = lacteos;
	}

	public JCheckBox getEnlatados() {
		return enlatados;
	}

	public void setEnlatados(JCheckBox enlatados) {
		this.enlatados = enlatados;
	}

	public JCheckBox getLimpieza() {
		return limpieza;
	}

	public void setLimpieza(JCheckBox limpieza) {
		this.limpieza = limpieza;
	}

	public JCheckBox getEspecias() {
		return especias;
	}

	public void setEspecias(JCheckBox especias) {
		this.especias = especias;
	}

	public JCheckBox getGrano() {
		return grano;
	}

	public void setGrano(JCheckBox grano) {
		this.grano = grano;
	}

	public JButton getComprar() {
		return comprar;
	}

	public void setComprar(JButton comprar) {
		this.comprar = comprar;
	}

	public JButton getCerrarSesion() {
		return cerrarSesion;
	}

	public void setCerrarSesion(JButton cerrarSesion) {
		this.cerrarSesion = cerrarSesion;
	}

	public Font getFuenteTitulo() {
		return fuenteTitulo;
	}

	public void setFuenteTitulo(Font fuenteTitulo) {
		this.fuenteTitulo = fuenteTitulo;
	}
	
	
	
	
}
