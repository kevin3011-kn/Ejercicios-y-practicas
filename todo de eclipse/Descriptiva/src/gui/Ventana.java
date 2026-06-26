package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;

import logica.Descriptiva;

import java.awt.Font;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ventana {

	private JFrame frmEstadisticaDescriptiva;
	private JTextField txtNum1;
	private JTextField txtNum2;
	private JTextField txtNum3;
	private JTextField txtNum4;
	private JTextField txtNum5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ventana window = new Ventana();
					window.frmEstadisticaDescriptiva.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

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
		frmEstadisticaDescriptiva = new JFrame();
		frmEstadisticaDescriptiva.setResizable(false);
		frmEstadisticaDescriptiva.setTitle("Estadistica Descriptiva");
		frmEstadisticaDescriptiva.setBounds(100, 100, 450, 300);
		frmEstadisticaDescriptiva.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEstadisticaDescriptiva.getContentPane().setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 0, 434, 2);
		frmEstadisticaDescriptiva.getContentPane().add(scrollPane);
		
		JLabel lblTitulo = new JLabel("Estadistica Descriptiva");
		lblTitulo.setForeground(Color.RED);
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(95, 13, 221, 29);
		frmEstadisticaDescriptiva.getContentPane().add(lblTitulo);
		
		JLabel lblNum1 = new JLabel("Número 1");
		lblNum1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNum1.setBounds(10, 56, 67, 14);
		frmEstadisticaDescriptiva.getContentPane().add(lblNum1);
		
		JLabel lblNum2 = new JLabel("Número 2");
		lblNum2.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNum2.setBounds(10, 85, 67, 14);
		frmEstadisticaDescriptiva.getContentPane().add(lblNum2);
		
		JLabel lblNum3 = new JLabel("Número 3");
		lblNum3.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNum3.setBounds(10, 113, 67, 14);
		frmEstadisticaDescriptiva.getContentPane().add(lblNum3);
		
		JLabel lblNum4 = new JLabel("Número 4");
		lblNum4.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNum4.setHorizontalAlignment(SwingConstants.TRAILING);
		lblNum4.setBounds(10, 141, 55, 14);
		frmEstadisticaDescriptiva.getContentPane().add(lblNum4);
		
		JLabel lblNum5 = new JLabel("Número 5");
		lblNum5.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNum5.setBounds(10, 167, 67, 14);
		frmEstadisticaDescriptiva.getContentPane().add(lblNum5);
		
		txtNum1 = new JTextField();
		txtNum1.setBounds(87, 53, 86, 20);
		frmEstadisticaDescriptiva.getContentPane().add(txtNum1);
		txtNum1.setColumns(10);
		
		txtNum2 = new JTextField();
		txtNum2.setBounds(87, 81, 86, 20);
		frmEstadisticaDescriptiva.getContentPane().add(txtNum2);
		txtNum2.setColumns(10);
		
		txtNum3 = new JTextField();
		txtNum3.setBounds(87, 111, 86, 20);
		frmEstadisticaDescriptiva.getContentPane().add(txtNum3);
		txtNum3.setColumns(10);
		
		txtNum4 = new JTextField();
		txtNum4.setBounds(87, 138, 86, 20);
		frmEstadisticaDescriptiva.getContentPane().add(txtNum4);
		txtNum4.setColumns(10);
		
		txtNum5 = new JTextField();
		txtNum5.setBounds(87, 164, 86, 20);
		frmEstadisticaDescriptiva.getContentPane().add(txtNum5);
		txtNum5.setColumns(10);
		
		JButton btnProme = new JButton("Promedio");
		btnProme.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					
					double num1= Double.parseDouble(txtNum1.getText());
					double num2= Double.parseDouble(txtNum1.getText());
					double num3= Double.parseDouble(txtNum1.getText());
					double num4= Double.parseDouble(txtNum1.getText());
					double num5= Double.parseDouble(txtNum1.getText());
				Descriptiva calculo =new Descriptiva(num1, num2, num3, num4, num5);
				double prom=calculo.promedio();
				JOptionPane.showMessageDialog(null, "el promedio es"+ prom);			
				}catch(NumberFormatException e2){
					JOptionPane.showMessageDialog(null,"error de formato","  aviso de error",0);
				}
			}
		});
		btnProme.setBounds(20, 215, 89, 23);
		frmEstadisticaDescriptiva.getContentPane().add(btnProme);
		
		JButton btnVarianza = new JButton("Varianza");
		btnVarianza.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
				double num1= Double.parseDouble(txtNum1.getText());
				double num2= Double.parseDouble(txtNum1.getText());
				double num3= Double.parseDouble(txtNum1.getText());
				double num4= Double.parseDouble(txtNum1.getText());
				double num5= Double.parseDouble(txtNum1.getText());
			Descriptiva calculo =new Descriptiva(num1, num2, num3, num4, num5);
			double varianza=calculo.varianza();
			JOptionPane.showMessageDialog(null, "la varianza es"+ varianza);
					
				}catch (NumberFormatException e2){
					JOptionPane.showMessageDialog(null,"error de formato","  aviso de error",0);
				}
			}
		});
		btnVarianza.setBounds(150, 215, 89, 23);
		frmEstadisticaDescriptiva.getContentPane().add(btnVarianza);
		
		JButton btnDesviación = new JButton("Desviacion");
		btnDesviación.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					double num1= Double.parseDouble(txtNum1.getText());
					double num2= Double.parseDouble(txtNum1.getText());
					double num3= Double.parseDouble(txtNum1.getText());
					double num4= Double.parseDouble(txtNum1.getText());
					double num5= Double.parseDouble(txtNum1.getText());
				Descriptiva calculo =new Descriptiva(num1, num2, num3, num4, num5);
				double desviacion=calculo.desviacion();
				JOptionPane.showMessageDialog(null, "la desviacion es:"+ desviacion);
						
					
				}catch(NumberFormatException e2){
					JOptionPane.showMessageDialog(null,"error de formato","  aviso de error",0);
				}
			}
		});
		btnDesviación.setBounds(272, 215, 89, 23);
		frmEstadisticaDescriptiva.getContentPane().add(btnDesviación);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setBounds(253, 167, 89, 23);
		frmEstadisticaDescriptiva.getContentPane().add(btnSalir);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(Ventana.class.getResource("/imagenes/estadística.jpg")));
		lblNewLabel.setBounds(223, 53, 169, 102);
		frmEstadisticaDescriptiva.getContentPane().add(lblNewLabel);
	}
}
