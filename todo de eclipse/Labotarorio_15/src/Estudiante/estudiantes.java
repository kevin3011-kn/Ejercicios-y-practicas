package Estudiante;

public class estudiantes {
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

}
