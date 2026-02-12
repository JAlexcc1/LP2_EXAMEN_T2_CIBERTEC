package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Inicio extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenu mnNewMenu_1;
	private JMenu mnNewMenu_2;
	private JMenuItem JDClientes;
	private JMenuItem JDConClientes;
	private JMenuItem mntmNewMenuItem_6;
	private JMenuItem JDConsultaProductosYServicios;
	private JMenuItem JDProductos;
	private JMenuItem JDServicios;

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Inicio frame = new Inicio();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Inicio() {
		setTitle("Menu");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 663, 483);
		
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		mnNewMenu = new JMenu("Archivo");
		menuBar.add(mnNewMenu);
		
		mntmNewMenuItem_6 = new JMenuItem("Salir");
		mnNewMenu.add(mntmNewMenuItem_6);
		
		mnNewMenu_1 = new JMenu("Mantenimiento");
		menuBar.add(mnNewMenu_1);
		
		JDClientes = new JMenuItem("Clientes");
		JDClientes.addActionListener(this);
		mnNewMenu_1.add(JDClientes);
		
		JDProductos = new JMenuItem("Productos");
		JDProductos.addActionListener(this);
		mnNewMenu_1.add(JDProductos);
		
		JDServicios = new JMenuItem("Servicios");
		JDServicios.addActionListener(this);
		mnNewMenu_1.add(JDServicios);
		
		mnNewMenu_2 = new JMenu("Consulta");
		menuBar.add(mnNewMenu_2);
		
		JDConClientes = new JMenuItem("Consulta Clientes");
		JDConClientes.addActionListener(this);
		mnNewMenu_2.add(JDConClientes);
		
		JDConsultaProductosYServicios = new JMenuItem("Consulta Productos y Servicios");
		JDConsultaProductosYServicios.addActionListener(this);
		mnNewMenu_2.add(JDConsultaProductosYServicios);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		setLocationRelativeTo(this);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == JDServicios) {
			actionPerformedJDServicios(e);
		}
		if (e.getSource() == JDConsultaProductosYServicios) {
			actionPerformedJDConsultaProductosYServicios(e);
		}
		if (e.getSource() == JDProductos) {
			actionPerformedJDProductosyServicios(e);
		}
		if (e.getSource() == JDConClientes) {
			actionPerformedJDConClientes(e);
		}
		if (e.getSource() == JDClientes) {
			actionPerformedJDClientes(e);
		}
	}
	protected void actionPerformedJDClientes(ActionEvent e) {
		MantCliente mc= new MantCliente();
		mc.setVisible(true);
	}
	
	
	protected void actionPerformedJDConClientes(ActionEvent e) {
		ConsultaCliente cc= new ConsultaCliente();
		cc.setVisible(true);
	}
	protected void actionPerformedJDProductosyServicios(ActionEvent e) {
		MantProductos mps = new MantProductos();
		mps.setVisible(true);
	}
	protected void actionPerformedJDConsultaProductosYServicios(ActionEvent e) {
		
		ConsultaProyServi cps = new ConsultaProyServi();
		cps.setVisible(true);
	}
	protected void actionPerformedJDServicios(ActionEvent e) {
		MantServicios ms= new MantServicios();
		ms.setVisible(true);
	}
}
