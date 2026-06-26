package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class principal {

	JFrame frame;

	/**
	 * Launch the application

	/**
	 * Create the application.
	 */
	public principal() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(principal.class.getResource("/imagenes/icono.png")));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblTitulo = new JLabel("APLICACIÓN DE POO EN INGENIERÍA ECONÓMICA");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTitulo.setBounds(63, 11, 316, 14);
		frame.getContentPane().add(lblTitulo);
		
		JLabel lblComunicacion = new JLabel("Este programa permite calcular el interés compuesto de una transacción económica");
		lblComunicacion.setBounds(10, 46, 414, 14);
		frame.getContentPane().add(lblComunicacion);
		
		JRadioButton rdbtnValorF = new JRadioButton("Valor Futuro");
		rdbtnValorF.setBounds(37, 86, 109, 23);
		frame.getContentPane().add(rdbtnValorF);
		
		JRadioButton rdbtnValorP = new JRadioButton("Valor Presente");
		rdbtnValorP.setBounds(37, 127, 109, 23);
		frame.getContentPane().add(rdbtnValorP);
		
		JRadioButton rdbtnTiempo = new JRadioButton("Tiempo");
		rdbtnTiempo.setBounds(37, 169, 109, 23);
		frame.getContentPane().add(rdbtnTiempo);
		
		JRadioButton rdbtnTasa = new JRadioButton("Tasa de Interes");
		rdbtnTasa.setBounds(37, 212, 109, 23);
		frame.getContentPane().add(rdbtnTasa);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setBounds(296, 216, 89, 23);
		frame.getContentPane().add(btnSalir);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(principal.class.getResource("/imagenes/MatemFinanciera.png")));
		lblNewLabel_2.setBounds(211, 90, 168, 115);
		frame.getContentPane().add(lblNewLabel_2);
	}
}
