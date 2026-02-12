package gui;

import java.awt.BorderLayout;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import arreglos.ArregloServicios;
import clases.Servicios;

public class MantServicios extends JDialog implements ActionListener {
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextArea txtDescripcion;
	private JTextField txtPrecio;
	private JButton btnAgregar, btnEditar, btnEliminar;
	private JTable table;
	private DefaultTableModel modelo;
	private ArregloServicios as;

	public static void main(String[] args) {
		try {
			MantServicios dialog = new MantServicios();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public MantServicios() {
		setTitle("Mantenimiento de Servicios");
		setBounds(100, 100, 720, 480);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		as = new ArregloServicios();

		JLabel lblDescripcion = new JLabel("Descripción:");
		lblDescripcion.setBounds(30, 25, 100, 14);
		contentPanel.add(lblDescripcion);

		txtDescripcion = new JTextArea();
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		JScrollPane scrollDesc = new JScrollPane(txtDescripcion);
		scrollDesc.setBounds(120, 20, 250, 60);
		contentPanel.add(scrollDesc);

		JLabel lblPrecio = new JLabel("Precio:");
		lblPrecio.setBounds(30, 95, 80, 14);
		contentPanel.add(lblPrecio);

		txtPrecio = new JTextField();
		txtPrecio.setBounds(120, 90, 100, 20);
		contentPanel.add(txtPrecio);

		btnAgregar = new JButton("Agregar");
		btnAgregar.setBounds(500, 25, 100, 25);
		btnAgregar.addActionListener(this);
		contentPanel.add(btnAgregar);

		btnEditar = new JButton("Editar");
		btnEditar.setBounds(500, 60, 100, 25);
		btnEditar.addActionListener(this);
		contentPanel.add(btnEditar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(500, 95, 100, 25);
		btnEliminar.addActionListener(this);
		contentPanel.add(btnEliminar);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 140, 680, 290);
		contentPanel.add(scrollPane);

		modelo = new DefaultTableModel(new Object[][] {}, new String[] { "Código", "Descripción", "Precio" });
		table = new JTable(modelo);
		scrollPane.setViewportView(table);

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int fila = table.getSelectedRow();
				if (fila >= 0) {
					txtDescripcion.setText(modelo.getValueAt(fila, 1).toString());
					txtPrecio.setText(modelo.getValueAt(fila, 2).toString());
				}
			}
		});

		listarTabla();
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAgregar)
			agregarServicio();
		else if (e.getSource() == btnEditar)
			editarServicio();
		else if (e.getSource() == btnEliminar)
			eliminarServicio();
	}

	private void agregarServicio() {
		try {
			String des = txtDescripcion.getText().trim();
			double pre = Double.parseDouble(txtPrecio.getText());
			if (des.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Ingrese una descripción.");
				return;
			}
			int cod = as.codigoCorrelativo();
			Servicios s = new Servicios(cod, des, pre);
			as.adicionar(s);
			listarTabla();
			limpiarCampos();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Datos inválidos o incompletos.");
		}
	}

	private void editarServicio() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Seleccione un servicio.");
			return;
		}
		try {
			Servicios s = as.obtener(fila);
			s.setDescripcion(txtDescripcion.getText());
			s.setPrecio(Double.parseDouble(txtPrecio.getText()));
			as.actualizarArchivo();
			listarTabla();
			limpiarCampos();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Error al editar servicio.");
		}
	}

	private void eliminarServicio() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Seleccione un servicio.");
			return;
		}

		int resp = JOptionPane.showConfirmDialog(this, "¿Eliminar servicio?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (resp == JOptionPane.YES_OPTION) {
			as.eliminar(fila);
			listarTabla();
			limpiarCampos();
		}
	}

	private void listarTabla() {
		modelo.setRowCount(0);
		for (int i = 0; i < as.tamanio(); i++) {
			Servicios s = as.obtener(i);
			Object[] fila = { s.getCodServicio(), s.getDescripcion(), s.getPrecio() };
			modelo.addRow(fila);
		}
	}

	private void limpiarCampos() {
		txtDescripcion.setText("");
		txtPrecio.setText("");
		txtDescripcion.requestFocus();
	}
}

