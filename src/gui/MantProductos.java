package gui;

import java.awt.BorderLayout;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import arreglos.ArregloProductos;
import clases.Productos;

public class MantProductos extends JDialog implements ActionListener {
	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtNombre, txtPrecio, txtStock;
	private JButton btnAgregar, btnEditar, btnEliminar;
	private JTable table;
	private DefaultTableModel modelo;
	private ArregloProductos ap;

	public static void main(String[] args) {
		try {
			MantProductos dialog = new MantProductos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public MantProductos() {
		setTitle("Mantenimiento de Productos");
		setBounds(100, 100, 720, 520);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		ap = new ArregloProductos();

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(30, 35, 70, 14);
		contentPanel.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(100, 32, 150, 20);
		contentPanel.add(txtNombre);

		JLabel lblPrecio = new JLabel("Precio:");
		lblPrecio.setBounds(30, 70, 70, 14);
		contentPanel.add(lblPrecio);

		txtPrecio = new JTextField();
		txtPrecio.setBounds(100, 67, 80, 20);
		contentPanel.add(txtPrecio);

		JLabel lblStock = new JLabel("Stock:");
		lblStock.setBounds(30, 105, 70, 14);
		contentPanel.add(lblStock);

		txtStock = new JTextField();
		txtStock.setBounds(100, 102, 50, 20);
		contentPanel.add(txtStock);

		btnAgregar = new JButton("Agregar");
		btnAgregar.setBounds(500, 30, 100, 25);
		btnAgregar.addActionListener(this);
		contentPanel.add(btnAgregar);

		btnEditar = new JButton("Editar");
		btnEditar.setBounds(500, 65, 100, 25);
		btnEditar.addActionListener(this);
		contentPanel.add(btnEditar);

		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(500, 100, 100, 25);
		btnEliminar.addActionListener(this);
		contentPanel.add(btnEliminar);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 150, 680, 320);
		contentPanel.add(scrollPane);

		modelo = new DefaultTableModel(new Object[][] {}, 
				new String[] { "Código", "Nombre", "Precio", "Stock" });
		table = new JTable(modelo);
		scrollPane.setViewportView(table);

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int fila = table.getSelectedRow();
				if (fila >= 0) {
					txtNombre.setText(modelo.getValueAt(fila, 1).toString());
					txtPrecio.setText(modelo.getValueAt(fila, 2).toString());
					txtStock.setText(modelo.getValueAt(fila, 3).toString());
				}
			}
		});

		listarTabla();
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnAgregar) agregarProducto();
		else if (e.getSource() == btnEditar) editarProducto();
		else if (e.getSource() == btnEliminar) eliminarProducto();
	}

	private void agregarProducto() {
		try {
			String nom = txtNombre.getText().trim();
			double pre = Double.parseDouble(txtPrecio.getText());
			int stk = Integer.parseInt(txtStock.getText());

			int cod = ap.codigoCorrelativo();
			Productos p = new Productos(cod, nom, pre, stk);
			ap.adicionar(p);

			listarTabla();
			limpiarCampos();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Datos inválidos o incompletos.");
		}
	}

	private void editarProducto() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Seleccione un producto.");
			return;
		}

		try {
			Productos p = ap.obtener(fila);
			p.setNombre(txtNombre.getText());
			p.setPrecio(Double.parseDouble(txtPrecio.getText()));
			p.setStock(Integer.parseInt(txtStock.getText()));

			ap.actualizarArchivo();
			listarTabla();
			limpiarCampos();
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Error al editar producto.");
		}
	}

	private void eliminarProducto() {
		int fila = table.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(this, "Seleccione un producto.");
			return;
		}

		int resp = JOptionPane.showConfirmDialog(this, "¿Eliminar producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
		if (resp == JOptionPane.YES_OPTION) {
			ap.eliminar(fila);
			listarTabla();
			limpiarCampos();
		}
	}

	private void listarTabla() {
		modelo.setRowCount(0);
		for (int i = 0; i < ap.tamanio(); i++) {
			Productos p = ap.obtener(i);
			Object[] fila = { p.getCodProducto(), p.getNombre(), p.getPrecio(), p.getStock() };
			modelo.addRow(fila);
		}
	}

	private void limpiarCampos() {
		txtNombre.setText("");
		txtPrecio.setText("");
		txtStock.setText("");
		txtNombre.requestFocus();
	}
}
