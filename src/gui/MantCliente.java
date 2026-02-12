package gui;

import java.awt.BorderLayout;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import clases.Cliente;
import arreglos.ArregloClientes;

public class MantCliente extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel, lblNombres, lblApellidos, lblNewLabel_3, lblNewLabel_1;
	private JTextField txtCodigo, txtNombres, txtApellidos, txtDNI, txtCelular;
	private JButton btnAgregar, btnEliminar;
	private JScrollPane scrollPane;
	private JTable table;
	private ArregloClientes ac;
	private DefaultTableModel modelo;

	public static void main(String[] args) {
		try {
			MantCliente dialog = new MantCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public MantCliente() {
		setTitle("Mantenimiento Cliente");
		setBounds(100, 100, 555, 448);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		ac = new ArregloClientes();

		lblNewLabel = new JLabel("Código");
		lblNewLabel.setBounds(21, 11, 76, 14);
		contentPanel.add(lblNewLabel);
		
		lblNombres = new JLabel("Nombres");
		lblNombres.setBounds(21, 36, 76, 14);
		contentPanel.add(lblNombres);
		
		lblApellidos = new JLabel("Apellidos");
		lblApellidos.setBounds(21, 61, 76, 14);
		contentPanel.add(lblApellidos);
		
		lblNewLabel_3 = new JLabel("DNI");
		lblNewLabel_3.setBounds(21, 86, 76, 14);
		contentPanel.add(lblNewLabel_3);
		
		lblNewLabel_1 = new JLabel("Celular");
		lblNewLabel_1.setBounds(21, 111, 76, 14);
		contentPanel.add(lblNewLabel_1);
		
		txtCodigo = new JTextField();
		txtCodigo.setBounds(93, 8, 70, 20);
		contentPanel.add(txtCodigo);
		
		txtNombres = new JTextField();
		txtNombres.setBounds(93, 33, 99, 20);
		contentPanel.add(txtNombres);
		
		txtApellidos = new JTextField();
		txtApellidos.setBounds(93, 58, 99, 20);
		contentPanel.add(txtApellidos);
		
		txtDNI = new JTextField();
		txtDNI.setBounds(93, 83, 99, 20);
		contentPanel.add(txtDNI);
		
		txtCelular = new JTextField();
		txtCelular.setBounds(93, 108, 99, 20);
		contentPanel.add(txtCelular);
		
		btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(this);
		btnAgregar.setBounds(412, 27, 89, 23);
		contentPanel.add(btnAgregar);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(412, 57, 89, 23);
		contentPanel.add(btnEliminar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 160, 519, 238);
		contentPanel.add(scrollPane);
		
		modelo = new DefaultTableModel(new Object[][] {}, new String[] {"Código", "Nombres", "Apellidos", "DNI", "Celular"});
		table = new JTable(modelo);
		scrollPane.setViewportView(table);

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int fila = table.getSelectedRow();
				if (fila >= 0 && fila < ac.tamanio()) {
					Cliente x = ac.obtener(fila);
					txtCodigo.setText("" + x.getCodCliente());
					txtNombres.setText(x.getNombres());
					txtApellidos.setText(x.getApellidos());
					txtDNI.setText(x.getDni());
					txtCelular.setText(x.getCelular());
				}
			}
		});

		listarTabla();
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnEliminar) {
			actionPerformedBtnEliminar(e);
		}
		if (e.getSource() == btnAgregar) {
			actionPerformedBtnAgregar(e);
		}
	}

	protected void actionPerformedBtnAgregar(ActionEvent e) {
		int codigo = ac.codigoCorrelativo();
		String nombres = txtNombres.getText();
		String apellidos = txtApellidos.getText();
		String dni = txtDNI.getText();
		String celular = txtCelular.getText();

		Cliente x = new Cliente(codigo, nombres, apellidos, dni, celular);
		ac.adicionar(x);
		listarTabla();
		limpiarFormulario();
	}

	protected void actionPerformedBtnEliminar(ActionEvent e) {
		int fila = table.getSelectedRow();
		if (fila >= 0) {
			Cliente x = ac.obtener(fila);
			ac.eliminar(x);
			listarTabla();
			limpiarFormulario();
		}
	}

	private void listarTabla() {
		modelo.setRowCount(0);
		for (int i = 0; i < ac.tamanio(); i++) {
			Cliente x = ac.obtener(i);
			Object[] fila = { x.getCodCliente(), x.getNombres(), x.getApellidos(), x.getDni(), x.getCelular() };
			modelo.addRow(fila);
		}
	}

	private void limpiarFormulario() {
		txtCodigo.setText("");
		txtNombres.setText("");
		txtApellidos.setText("");
		txtDNI.setText("");
		txtCelular.setText("");
	}
}
