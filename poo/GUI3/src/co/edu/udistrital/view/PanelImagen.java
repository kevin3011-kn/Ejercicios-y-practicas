package co.edu.udistrital.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class PanelImagen extends JPanel{
	
	private JLabel eimagen;

	public PanelImagen() {
		setLayout(new FlowLayout());
		setBackground(Color.WHITE);
		setBorder(new TitledBorder("Imagen de la persona "));
		inicializarComponentes();
		setVisible(true);
	}
	
	public void inicializarComponentes() {
		
		eimagen = new JLabel();
		add(eimagen);
		
	}
	
	public void cambiarImagen(String elem) {
		
		if(elem.equals("")) {
			eimagen.setIcon(null);
		}else {
			ImageIcon im = new ImageIcon(getClass().getResource("/imagenes/"+elem+".jpg"));
			ImageIcon icono = new ImageIcon(im.getImage().getScaledInstance(this.getWidth()-30, this.getHeight()-30,
					Image.SCALE_DEFAULT));
			
			eimagen.setIcon(icono);
		}
	}
}
