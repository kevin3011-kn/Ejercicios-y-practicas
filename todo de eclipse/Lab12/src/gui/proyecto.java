package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import matematicas.EcuacionSegundoGrado;

import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class proyecto {

	private JFrame frmEcuacion;
	private JTextField txtNum1;
	private JTextField txtNum2;
	private JTextField txtNum3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					proyecto window = new proyecto();
					window.frmEcuacion.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public proyecto() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmEcuacion = new JFrame();
		frmEcuacion.setAlwaysOnTop(true);
		frmEcuacion.setFont(new Font("Dialog", Font.BOLD, 12));
		frmEcuacion.setAutoRequestFocus(false);
		frmEcuacion.setTitle("ECUACION");
		frmEcuacion.setBounds(100, 100, 450, 300);
		frmEcuacion.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmEcuacion.getContentPane().setLayout(null);
		
		JLabel lblEcuacionSegundoGrado = new JLabel("Ecuacion de Segundo Grado");
		lblEcuacionSegundoGrado.setForeground(new Color(0, 0, 255));
		lblEcuacionSegundoGrado.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 15));
		lblEcuacionSegundoGrado.setBounds(114, 11, 187, 23);
		frmEcuacion.getContentPane().add(lblEcuacionSegundoGrado);
		
		JLabel lblLetraA = new JLabel("Numero (A)");
		lblLetraA.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		lblLetraA.setBounds(27, 44, 67, 14);
		frmEcuacion.getContentPane().add(lblLetraA);
		
		JLabel lblLetraB = new JLabel("Numero (B)");
		lblLetraB.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		lblLetraB.setBounds(27, 87, 67, 14);
		frmEcuacion.getContentPane().add(lblLetraB);
		
		JLabel lblLetraC = new JLabel("Numero (C)");
		lblLetraC.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		lblLetraC.setBounds(27, 121, 67, 14);
		frmEcuacion.getContentPane().add(lblLetraC);
		
		txtNum1 = new JTextField();
		txtNum1.setBounds(114, 42, 86, 20);
		frmEcuacion.getContentPane().add(txtNum1);
		txtNum1.setColumns(10);
		
		txtNum2 = new JTextField();
		txtNum2.setBounds(114, 82, 86, 20);
		frmEcuacion.getContentPane().add(txtNum2);
		txtNum2.setColumns(10);
		
		txtNum3 = new JTextField();
		txtNum3.setBounds(114, 118, 86, 20);
		frmEcuacion.getContentPane().add(txtNum3);
		txtNum3.setColumns(10);
		
		JButton btnCalcular = new JButton("Calcular");
		btnCalcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double num1;
				double num2;
				double num3=0;
			try {
				
				num1= Double.parseDouble(txtNum1.getText());
				num2= Double.parseDouble(txtNum2.getText());
				num2= Double.parseDouble(txtNum3.getText());
				EcuacionSegundoGrado calculo = new EcuacionSegundoGrado (num1,num2,num3);
				double[] operacion = calculo.solucion();
				
				JOptionPane.showMessageDialog(null,"Las soluciones de la ecuación son: x1 = " + operacion[0] + ", x2 = " + operacion[1]);
		            
		            if(operacion[0]==operacion[1]) {
		            	JOptionPane.showMessageDialog(null," la ecuacion tiene unica respuesta" );
		            }
			}catch(NumberFormatException e2) {
				JOptionPane.showMessageDialog(null, "Error de Formato, Intente nuevamente");
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			}
		});
		btnCalcular.setFont(new Font("Times New Roman", Font.BOLD, 13));
		btnCalcular.setBounds(68, 184, 89, 23);
		frmEcuacion.getContentPane().add(btnCalcular);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setFont(new Font("Times New Roman", Font.BOLD, 13));
		btnSalir.setBounds(262, 184, 89, 23);
		frmEcuacion.getContentPane().add(btnSalir);
	}
}
