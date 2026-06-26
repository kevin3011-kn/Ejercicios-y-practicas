package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;


public class Ventana {

	//Se crea el frame para separar el main
	public JFrame frame;
	//Se crea el grupo de botones
	private ButtonGroup bg = new ButtonGroup();

	/**
	 * Create the application.
	 */
	public Ventana() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(Ventana.class.getResource("/imagenes/icono.jpg")));
		frame.setBounds(100, 100, 455, 329);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblTitulo = new JLabel("Seleccionador de im\u00E1genes");
		lblTitulo.setForeground(new Color(0, 0, 255));
		lblTitulo.setBackground(new Color(255, 0, 255));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblTitulo.setBounds(87, 29, 265, 21);
		frame.getContentPane().add(lblTitulo);
		final PrimImag window2=new PrimImag();
		final SegImag window3=new SegImag();
		final TercImag window4=new TercImag();
		final CuartImag window5=new CuartImag();

		
		JRadioButton rdbPi = new JRadioButton("Primera imagen");
		rdbPi.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				window2.setVisible(true);
				dispose();
			}
		});
		rdbPi.setBounds(224, 77, 145, 23);
		frame.getContentPane().add(rdbPi);
		
		JRadioButton rdbSi = new JRadioButton("Segunda imagen");
		rdbSi.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				window3.setVisible(true);
				dispose();
			}
		});
		rdbSi.setBounds(224, 115, 145, 23);
		frame.getContentPane().add(rdbSi);
		
		JRadioButton rdbTi = new JRadioButton("Tecera imagen");
		rdbTi.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				window4.setVisible(true);
				dispose();
			}
		});
		rdbTi.setBounds(224, 155, 145, 23);
		frame.getContentPane().add(rdbTi);
		
		JRadioButton rdbCi = new JRadioButton("Cuarta imagen");
		rdbCi.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				window5.setVisible(true);
				dispose();
			}
		});
		rdbCi.setBounds(224, 193, 145, 23);
		frame.getContentPane().add(rdbCi);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setIcon(new ImageIcon(Ventana.class.getResource("/imagenes/computad.png")));
		lblNewLabel.setBounds(42, 77, 179, 157);
		frame.getContentPane().add(lblNewLabel);
		
		//Seleccionador de RadioButton
		bg.add(rdbPi);
		bg.add(rdbSi);
		bg.add(rdbTi);
		bg.add(rdbCi);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setBackground(new Color(0, 255, 255));
		btnSalir.setBounds(319, 247, 89, 23);
		frame.getContentPane().add(btnSalir);
		
		
	}

	protected void dispose() {
		//Visualiza la ventana respectiva.
	}
}
