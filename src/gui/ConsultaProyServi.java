package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;

public class ConsultaProyServi extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JTextArea txtProductos;
    private JTextArea txtServicios;
    private JButton btnConsulta;

    public static void main(String[] args) {
        try {
            ConsultaProyServi dialog = new ConsultaProyServi();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ConsultaProyServi() {
        setTitle("Consulta de Productos y Servicios");
        setBounds(100, 100, 713, 521);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        btnConsulta = new JButton("Consultar Productos y Servicios");
        btnConsulta.setFont(new Font("Times New Roman", Font.BOLD, 16));
        btnConsulta.setBounds(194, 42, 271, 45);
        btnConsulta.addActionListener(this);
        contentPanel.add(btnConsulta);

        JScrollPane scrollProd = new JScrollPane();
        scrollProd.setBounds(14, 125, 313, 342);
        contentPanel.add(scrollProd);

        txtProductos = new JTextArea();
        txtProductos.setEditable(false);
        scrollProd.setViewportView(txtProductos);

        JScrollPane scrollServ = new JScrollPane();
        scrollServ.setBounds(374, 125, 313, 342);
        contentPanel.add(scrollServ);

        txtServicios = new JTextArea();
        txtServicios.setEditable(false);
        scrollServ.setViewportView(txtServicios);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnConsulta) {
            mostrarProductos();
            mostrarServicios();
        }
    }

    private void mostrarProductos() {
        File archivo = new File("productos.txt");
        if (!archivo.exists()) {
            txtProductos.setText("⚠ No se encontró el archivo productos.txt");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            StringBuilder contenido = new StringBuilder("*** LISTA DE PRODUCTOS ***\n\n");
            String linea;
            int contador = 1;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;

                // Separar por ';'
                String[] datos = linea.split(";");
                if (datos.length >= 4) {
                    contenido.append("Producto N° ").append(contador++).append("\n");
                    contenido.append("Código: ").append(datos[0]).append("\n");
                    contenido.append("Producto: ").append(datos[1]).append("\n");
                    contenido.append("Precio: ").append(datos[2]).append("\n");
                    contenido.append("Stock: ").append(datos[3]).append("\n");
                    contenido.append("****************************\n");
                }
            }

            if (contador == 1) {
                contenido.append("No hay productos registrados.");
            }

            txtProductos.setText(contenido.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al leer productos.txt: " + ex.getMessage());
        }
    }

    private void mostrarServicios() {
        File archivo = new File("servicios.txt");
        if (!archivo.exists()) {
            txtServicios.setText("⚠ No se encontró el archivo servicios.txt");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            StringBuilder contenido = new StringBuilder("*** LISTA DE SERVICIOS ***\n\n");
            String linea;
            int contador = 1;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;

               
                String[] datos = linea.split(";");
                if (datos.length >= 3) {
                    contenido.append("Servicio N° ").append(contador++).append("\n");
                    contenido.append("Código: ").append(datos[0]).append("\n");
                    contenido.append("Descripción: ").append(datos[1]).append("\n");
                    contenido.append("Precio: ").append(datos[2]).append("\n");
                    contenido.append("****************************\n");
                }
            }

            if (contador == 1) {
                contenido.append("No hay servicios registrados.");
            }

            txtServicios.setText(contenido.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al leer servicios.txt: " + ex.getMessage());
        }
    }
}
