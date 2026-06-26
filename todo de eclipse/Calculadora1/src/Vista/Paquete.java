package Vista;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import Logica.Calculadora;
import Logica.Dividir;
import Logica.Multiplicar;
import Logica.Restar;
import Logica.Sumar;

import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Paquete {

	private JFrame frame;
	private JTextField txtNum1;
	private JTextField txtNum2;
	Calculadora calculo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Paquete window = new Paquete();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Paquete() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Calculadora");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 32));
		lblNewLabel.setBounds(109, 11, 193, 31);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Digite el primer numero");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(22, 45, 139, 30);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Digite el segundo numero");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_2.setBounds(22, 97, 149, 17);
		frame.getContentPane().add(lblNewLabel_2);
		
		txtNum1 = new JTextField();
		txtNum1.setBounds(174, 53, 250, 20);
		frame.getContentPane().add(txtNum1);
		txtNum1.setColumns(10);
		
		txtNum2 = new JTextField();
		txtNum2.setBounds(174, 94, 250, 20);
		frame.getContentPane().add(txtNum2);
		txtNum2.setColumns(10);
		
		JLabel lblResultado = new JLabel("");
		lblResultado.setBounds(258, 205, 166, 33);
		frame.getContentPane().add(lblResultado);
		
		JButton btnSumar = new JButton("Sumar");
		btnSumar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//realiza la suma de dos numeros 
				
				double num1;
				double num2;
			try {
				
				num1= Double.parseDouble(txtNum1.getText());
				num2= Double.parseDouble(txtNum2.getText());
				calculo = new Sumar (num1,num2);
				double suma = calculo.operacion();
				lblResultado.setText(String.valueOf(suma));
			}catch(NumberFormatException e2) {
				JOptionPane.showMessageDialog(null, "Solo se aceptan numeros");
			}
			}
		});
		btnSumar.setBounds(10, 152, 89, 23);
		frame.getContentPane().add(btnSumar);
		
		JButton btnDividir = new JButton("Dividir");
		btnDividir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//realiza la division de dos numeros
				double num1;
				double num2 ;
				
			try {
				
				num1= Double.parseDouble(txtNum1.getText());
				num2= Double.parseDouble(txtNum2.getText());
				if(num2!=0) {
				calculo = new Dividir (num1,num2);
				double divide = calculo.operacion();
				lblResultado.setText(String.valueOf(divide));
				}
				else {
					JOptionPane.showMessageDialog(null, "No se puede hacer division por cero");
				}
				
				
			}catch(NumberFormatException e2) {
				
				JOptionPane.showMessageDialog(null, "Solo se aceptan numeros");
				
			}
			}
		});
		btnDividir.setBounds(120, 152, 89, 23);
		frame.getContentPane().add(btnDividir);
		
		JButton btnRestar = new JButton("Restar");
		btnRestar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// realiza la resta de dos numeros 
				double num1;
				double num2;
			try {
				
				num1= Double.parseDouble(txtNum1.getText());
				num2= Double.parseDouble(txtNum2.getText());
				calculo = new Restar (num1,num2);
				double resta = calculo.operacion();
				lblResultado.setText(String.valueOf(resta));
			}catch(NumberFormatException e2) {
				
				JOptionPane.showMessageDialog(null, "Solo se aceptan numeros");
				
			}
			}
		});
		btnRestar.setBounds(229, 152, 89, 23);
		frame.getContentPane().add(btnRestar);
		
		JButton btnMultiplicar = new JButton("Multiplicar");
		btnMultiplicar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// realiza la multiplicacion de dos numeros
				
				double num1;
				double num2;
			try {
				
				num1= Double.parseDouble(txtNum1.getText());
				num2= Double.parseDouble(txtNum2.getText());
				calculo = new Multiplicar (num1,num2);
				double multi = calculo.operacion();
				lblResultado.setText(String.valueOf(multi));
			}catch(NumberFormatException e2) {
				
				JOptionPane.showMessageDialog(null, "Solo se aceptan numeros");
				
			}
				
			}
		});
		btnMultiplicar.setBounds(328, 152, 89, 23);
		frame.getContentPane().add(btnMultiplicar);
		
		JLabel lblNewLabel_3 = new JLabel("El resultado de la operacion es:");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_3.setBounds(34, 216, 193, 14);
		frame.getContentPane().add(lblNewLabel_3);
		
		
	}
}
