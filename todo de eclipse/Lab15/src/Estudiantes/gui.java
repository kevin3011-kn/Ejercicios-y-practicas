package Estudiantes;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;



import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.awt.event.ActionEvent;

public class gui {

	private JFrame frame;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField Codigo;
	private JTextField txtPrimerP;
	private JTextField txtSegundoP;
	private JTextField txtTercerP;
	private JTable table;
	private DefaultTableModel tableModel;
	private List<Estudiante> estudiantes;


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

	

	
	public gui() {
        estudiantes = new ArrayList<>();
        initialize();
    }

	
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(Color.CYAN);
		frame.setBounds(100, 100, 718, 460);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre ");
		lblNombre.setBounds(25, 27, 82, 14);
		frame.getContentPane().add(lblNombre);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setBounds(25, 65, 60, 14);
		frame.getContentPane().add(lblApellido);
		
		JLabel lblCod = new JLabel("Codigo");
		lblCod.setBounds(25, 104, 46, 14);
		frame.getContentPane().add(lblCod);
		
		JLabel lblPrimerP = new JLabel("Primer parcial");
		lblPrimerP.setBounds(25, 141, 109, 14);
		frame.getContentPane().add(lblPrimerP);
		
		JLabel lblSegundoP = new JLabel("Seegundo parcial");
		lblSegundoP.setBounds(25, 180, 109, 14);
		frame.getContentPane().add(lblSegundoP);
		
		JLabel lblTercerparcial = new JLabel("Tercer parcial");
		lblTercerparcial.setBounds(25, 219, 109, 14);
		frame.getContentPane().add(lblTercerparcial);
		
		txtNombre = new JTextField();
		txtNombre.setBounds(144, 24, 86, 20);
		frame.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);
		
		txtApellido = new JTextField();
		txtApellido.setBounds(144, 62, 86, 20);
		frame.getContentPane().add(txtApellido);
		txtApellido.setColumns(10);
		
		Codigo = new JTextField();
		Codigo.setBounds(144, 101, 86, 20);
		frame.getContentPane().add(Codigo);
		Codigo.setColumns(10);
		
		txtPrimerP = new JTextField();
		txtPrimerP.setBounds(144, 138, 86, 20);
		frame.getContentPane().add(txtPrimerP);
		txtPrimerP.setColumns(10);
		
		txtSegundoP = new JTextField();
		txtSegundoP.setBounds(144, 177, 86, 20);
		frame.getContentPane().add(txtSegundoP);
		txtSegundoP.setColumns(10);
		
		txtTercerP = new JTextField();
		txtTercerP.setBounds(144, 216, 86, 20);
		frame.getContentPane().add(txtTercerP);
		txtTercerP.setColumns(10);
		
		 tableModel = new DefaultTableModel();
	        tableModel.addColumn("Nombre");
	        tableModel.addColumn("Apellido");
	        tableModel.addColumn("Código");
	        tableModel.addColumn("Nota Definitiva");

	        table = new JTable(tableModel);
	        JScrollPane scrollPane = new JScrollPane(table);
	        scrollPane.setBounds(326, 26, 320, 340);
	        frame.getContentPane().add(scrollPane);
		
		JButton btnCrear = new JButton("Crear");
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre;
			    String apellido;
			    int codigo;
			    double notaParcial1;
			    double notaParcial2;
			    double notaFinal;
			    
				try {
					
					nombre= (txtNombre.getText());
					apellido= (txtApellido.getText());
					codigo = Integer.parseInt(Codigo.getText());
					notaParcial1 = Double.parseDouble(txtPrimerP.getText());
					notaParcial2= Double.parseDouble(txtSegundoP.getText());
					notaFinal= Double.parseDouble(txtTercerP.getText());
					
					
					Estudiante estudiante = new Estudiante(nombre, apellido, codigo, notaParcial1, notaParcial2, notaFinal);
			        estudiantes.add(estudiante);
			        
			        FileOutputStream fileOut = new FileOutputStream("calificaciones.txt");
                    ObjectOutputStream out = new ObjectOutputStream(fileOut);
                    out.writeObject(estudiante);
                    out.close();
                    fileOut.close();
			        
			        Object[] rowData = { nombre, apellido, codigo, estudiante.NotaDefinitiva() };
			        tableModel.addRow(rowData);

			        limpiarCampos();
					
				}catch(IOException ex) {
					JOptionPane.showMessageDialog(null, "error");
				}
			}
		});
		btnCrear.setBounds(25, 325, 89, 23);
		frame.getContentPane().add(btnCrear);
		
		JButton btnCargar = new JButton("Cargar");
		btnCargar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				File file = new File("calificaciones.txt");
		        try (Scanner scanner = new Scanner(file)) {
		            estudiantes.clear();
		            tableModel.setRowCount(0);
		            while (scanner.hasNextLine()) {
		                String registro = scanner.nextLine();
		                String[] datos = registro.split(",");
		                String nombre = datos[0];
		                String apellido = datos[1];
		                int codigo = Integer.parseInt(datos[2]);
		                double parcial1 = Double.parseDouble(datos[3]);
		                double parcial2 = Double.parseDouble(datos[4]);
		                double examenFinal = Double.parseDouble(datos[5]);

		                Estudiante estudiante = new Estudiante(nombre, apellido, codigo, parcial1, parcial2, examenFinal);
		                estudiantes.add(estudiante);
		                Object[] rowData = { nombre, apellido, codigo, estudiante.NotaDefinitiva() };
		                tableModel.addRow(rowData);
		            }
		            JOptionPane.showMessageDialog(null, "Cargado");
		        } catch (IOException e2) {
		            e2.printStackTrace();
		        }
			}
		});
		btnCargar.setBounds(25, 289, 89, 23);
		frame.getContentPane().add(btnCargar);
		
		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int selectedRow = table.getSelectedRow();
		        if (selectedRow >= 0) {
		            estudiantes.remove(selectedRow);
		            tableModel.removeRow(selectedRow);
		        }
			}
		});
		btnBorrar.setBounds(25, 363, 89, 23);
		frame.getContentPane().add(btnBorrar);
		
		JButton btnSalir = new JButton("Salir");
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnSalir.setBounds(133, 289, 89, 23);
		frame.getContentPane().add(btnSalir);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				File file = new File("calificaciones.txt");
		        try (FileWriter writer = new FileWriter(file)) {
		            for (Estudiante estudiante : estudiantes) {
		                String registro = estudiante.getNombre() + "," + estudiante.getApellido() + ","
		                        + estudiante.getCodigo() + "," + estudiante.getNotaParcial1() + "," + estudiante.getNotaParcial2()
		                        + "," + estudiante.getNotaFinal();
		                writer.write(registro + System.lineSeparator());
		            }
		            writer.flush();
		            writer.close();
		            JOptionPane.showMessageDialog(null, "guardado");
		        } catch (IOException e1) {
		            e1.printStackTrace();
		        }
			}
		});
		btnGuardar.setBounds(133, 325, 89, 23);
		frame.getContentPane().add(btnGuardar);
	}
	 private void limpiarCampos() {
	        txtNombre.setText("");
	        txtApellido.setText("");
	        Codigo.setText("");;
	        txtPrimerP.setText("");
	        txtSegundoP.setText("");
	        txtTercerP.setText("");
	    }
}
