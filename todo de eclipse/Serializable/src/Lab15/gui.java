package Lab15;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;



import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.awt.event.ActionEvent;

public class gui {

	private JFrame frame;
	private JTextField txtNombre1;
	private JTextField txtEdad1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					gui window = new gui();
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
	public gui() {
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
		
		JLabel lblTitulo = new JLabel("Serializacion de archivos ");
		lblTitulo.setBounds(135, 23, 179, 14);
		frame.getContentPane().add(lblTitulo);
		
		JLabel lblNombre = new JLabel("Ingrese el nombre");
		lblNombre.setBounds(37, 72, 109, 14);
		frame.getContentPane().add(lblNombre);
		
		JLabel lblEdad = new JLabel("Ingrese la edad");
		lblEdad.setBounds(37, 113, 109, 14);
		frame.getContentPane().add(lblEdad);
		
		txtNombre1 = new JTextField();
		txtNombre1.setBounds(213, 69, 86, 20);
		frame.getContentPane().add(txtNombre1);
		txtNombre1.setColumns(10);
		
		txtEdad1 = new JTextField();
		txtEdad1.setBounds(213, 110, 86, 20);
		frame.getContentPane().add(txtEdad1);
		txtEdad1.setColumns(10);
		
		JButton btnSeializar = new JButton("Serializar");
		btnSeializar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String nombre = txtNombre1.getText();
                int edad = Integer.parseInt(txtEdad1.getText());
                Persona persona = new Persona(nombre, edad);

                // Serializar objeto en un archivo
                try {
                    FileOutputStream fileOut = new FileOutputStream("persona.ser");
                    ObjectOutputStream out = new ObjectOutputStream(fileOut);
                    out.writeObject(persona);
                    out.close();
                    fileOut.close();
                    JOptionPane.showMessageDialog(frame, "La persona ha sido guardada en el archivo persona.ser");
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
			}
		});
		btnSeializar.setBounds(58, 210, 89, 23);
		frame.getContentPane().add(btnSeializar);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				System.exit(0);
			}
		});
		btnSalir.setBounds(276, 210, 89, 23);
		frame.getContentPane().add(btnSalir);
	}
}
