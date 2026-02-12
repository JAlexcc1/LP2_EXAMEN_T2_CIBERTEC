package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import arreglos.ArregloClientes;
import clases.Cliente;

public class ConsultaCliente extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JButton btnConsultar;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private ArregloClientes ac;

	public static void main(String[] args) {
		try {
			ConsultaCliente dialog = new ConsultaCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ConsultaCliente() {
		setTitle("Consulta de Clientes");
		setBounds(100, 100, 575, 470);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		ac = new ArregloClientes();

		btnConsultar = new JButton("Consultar Clientes");
		btnConsultar.addActionListener(this);
		btnConsultar.setFont(new Font("Impact", Font.PLAIN, 17));
		btnConsultar.setBounds(180, 24, 220, 45);
		contentPanel.add(btnConsultar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 90, 542, 330);
		contentPanel.add(scrollPane);

		textArea = new JTextArea();
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
		scrollPane.setViewportView(textArea);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnConsultar) {
			actionPerformedBtnConsultar(e);
		}
	}

	protected void actionPerformedBtnConsultar(ActionEvent e) {
		textArea.setText(""); 

		if (ac.tamanio() == 0) {
			textArea.setText("No hay clientes registrados.");
			return;
		}

		String cabecera = String.format("%-8s %-15s %-15s %-12s %-10s\n", 
				"CÓDIGO", "NOMBRES", "APELLIDOS", "DNI", "CELULAR");
		textArea.append(cabecera);
		textArea.append("**************************************************************\n");

		for (int i = 0; i < ac.tamanio(); i++) {
			Cliente x = ac.obtener(i);
			String linea = String.format("%-8d %-15s %-15s %-12s %-10s\n",
					x.getCodCliente(), x.getNombres(), x.getApellidos(), x.getDni(), x.getCelular());
			textArea.append(linea);
		}
	}
}
