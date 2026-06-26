package interfaz;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ProgramaEstudiantesGUI {

    private JFrame frame;
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldCodigo;
    private JTextField textFieldParcial1;
    private JTextField textFieldParcial2;
    private JTextField textFieldExamenFinal;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<Estudiante> estudiantes;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ProgramaEstudiantesGUI window = new ProgramaEstudiantesGUI();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public ProgramaEstudiantesGUI() {
        estudiantes = new ArrayList<>();
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(10, 10, 70, 20);
        frame.getContentPane().add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setBounds(90, 10, 120, 20);
        frame.getContentPane().add(textFieldNombre);
        textFieldNombre.setColumns(10);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(10, 40, 70, 20);
        frame.getContentPane().add(lblApellido);

        textFieldApellido = new JTextField();
        textFieldApellido.setBounds(90, 40, 120, 20);
        frame.getContentPane().add(textFieldApellido);
        textFieldApellido.setColumns(10);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(10, 70, 70, 20);
        frame.getContentPane().add(lblCodigo);

        textFieldCodigo = new JTextField();
        textFieldCodigo.setBounds(90, 70, 120, 20);
        frame.getContentPane().add(textFieldCodigo);
        textFieldCodigo.setColumns(10);

        JLabel lblParcial1 = new JLabel("Parcial I:");
        lblParcial1.setBounds(10, 100, 70, 20);
        frame.getContentPane().add(lblParcial1);

        textFieldParcial1 = new JTextField();
        textFieldParcial1.setBounds(90, 100, 120, 20);
        frame.getContentPane().add(textFieldParcial1);
        textFieldParcial1.setColumns(10);

        JLabel lblParcial2 = new JLabel("Parcial II:");
        lblParcial2.setBounds(10, 130, 70, 20);
        frame.getContentPane().add(lblParcial2);

        textFieldParcial2 = new JTextField();
        textFieldParcial2.setBounds(90, 130, 120, 20);
        frame.getContentPane().add(textFieldParcial2);
        textFieldParcial2.setColumns(10);

        JLabel lblExamenFinal = new JLabel("Examen Final:");
        lblExamenFinal.setBounds(10, 160, 90, 20);
        frame.getContentPane().add(lblExamenFinal);

        textFieldExamenFinal = new JTextField();
        textFieldExamenFinal.setBounds(110, 160, 100, 20);
        frame.getContentPane().add(textFieldExamenFinal);
        textFieldExamenFinal.setColumns(10);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(10, 200, 100, 30);
        frame.getContentPane().add(btnAgregar);
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarEstudiante();
            }
        });

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(120, 200, 100, 30);
        frame.getContentPane().add(btnEliminar);
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarEstudiante();
            }
        });

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(10, 250, 100, 30);
        frame.getContentPane().add(btnGuardar);
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarRegistros();
            }
        });

        JButton btnCargar = new JButton("Cargar");
        btnCargar.setBounds(120, 250, 100, 30);
        frame.getContentPane().add(btnCargar);
        btnCargar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cargarRegistros();
            }
        });

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Nombre");
        tableModel.addColumn("Apellido");
        tableModel.addColumn("Código");
        tableModel.addColumn("Nota Definitiva");

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(250, 10, 320, 340);
        frame.getContentPane().add(scrollPane);
    }

    private void agregarEstudiante() {
        String nombre = textFieldNombre.getText();
        String apellido = textFieldApellido.getText();
        int codigo = Integer.parseInt(textFieldCodigo.getText());
        double parcial1 = Double.parseDouble(textFieldParcial1.getText());
        double parcial2 = Double.parseDouble(textFieldParcial2.getText());
        double examenFinal = Double.parseDouble(textFieldExamenFinal.getText());

        Estudiante estudiante = new Estudiante(nombre, apellido, codigo, parcial1, parcial2, examenFinal);
        estudiantes.add(estudiante);
        Object[] rowData = { nombre, apellido, codigo, estudiante.calcularNotaDefinitiva() };
        tableModel.addRow(rowData);

        limpiarCampos();
    }

    private void eliminarEstudiante() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            estudiantes.remove(selectedRow);
            tableModel.removeRow(selectedRow);
        }
    }

    private void guardarRegistros() {
        File file = new File("calificaciones.txt");
        try (FileWriter writer = new FileWriter(file)) {
            for (Estudiante estudiante : estudiantes) {
                String registro = estudiante.getNombre() + "," + estudiante.getApellido() + ","
                        + estudiante.getCodigo() + "," + estudiante.getParcial1() + "," + estudiante.getParcial2()
                        + "," + estudiante.getExamenFinal();
                writer.write(registro + System.lineSeparator());
            }
            writer.flush();
            writer.close();
            System.out.println("Registros guardados correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cargarRegistros() {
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
                Object[] rowData = { nombre, apellido, codigo, estudiante.calcularNotaDefinitiva() };
                tableModel.addRow(rowData);
            }
            System.out.println("Registros cargados correctamente.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void limpiarCampos() {
        textFieldNombre.setText("");
        textFieldApellido.setText("");
        textFieldCodigo.setText("");
        textFieldParcial1.setText("");
        textFieldParcial2.setText("");
        textFieldExamenFinal.setText("");
    }
}