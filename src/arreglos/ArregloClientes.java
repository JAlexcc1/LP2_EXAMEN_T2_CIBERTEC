package arreglos;

import java.io.*;
import java.util.ArrayList;
import clases.Cliente;

public class ArregloClientes {
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public ArregloClientes() {
        cargarClientes();
    }

    public void adicionar(Cliente x) {
        clientes.add(x);
        grabarClientes();
    }

    public void eliminar(Cliente x) {
        clientes.remove(x);
        grabarClientes();
    }

    public int tamanio() {
        return clientes.size();
    }

    public Cliente obtener(int i) {
        return clientes.get(i);
    }

    public int codigoCorrelativo() {
        if (tamanio() == 0)
            return 1001;
        else
            return obtener(tamanio() - 1).getCodCliente() + 1;
    }

    public void grabarClientes() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("clientes.txt"))) {
            for (Cliente x : clientes) {
                pw.println(x.toString());
            }
        } catch (Exception e) {
        }
    }

    public void cargarClientes() {
        try (BufferedReader br = new BufferedReader(new FileReader("clientes.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] s = linea.split(";");
                int codigo = Integer.parseInt(s[0].trim());
                String nombres = s[1].trim();
                String apellidos = s[2].trim();
                String dni = s[3].trim();
                String celular = s[4].trim();
                clientes.add(new Cliente(codigo, nombres, apellidos, dni, celular));
            }
        } catch (Exception e) {
        }
    }
}
