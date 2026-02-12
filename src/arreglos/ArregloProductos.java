package arreglos;

import java.io.*;
import java.util.ArrayList;
import clases.Productos;

public class ArregloProductos {
	private ArrayList<Productos> lista;
	private final String RUTA = "productos.txt";

	public ArregloProductos() {
		lista = new ArrayList<Productos>();
		cargar();
	}

	public void adicionar(Productos p) {
		lista.add(p);
		grabar();
	}

	public int tamanio() {
		return lista.size();
	}

	public Productos obtener(int i) {
		return lista.get(i);
	}

	public void eliminar(int indice) {
		lista.remove(indice);
		grabar();
	}

	public void actualizarArchivo() {
		grabar();
	}

	public int codigoCorrelativo() {
		if (lista.size() == 0)
			return 1001;
		else
			return lista.get(lista.size() - 1).getCodProducto() + 1;
	}

	private void grabar() {
		try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA))) {
			for (Productos p : lista)
				pw.println(p.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void cargar() {
		try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] partes = linea.split(";");
				int cod = Integer.parseInt(partes[0]);
				String nom = partes[1];
				double pre = Double.parseDouble(partes[2]);
				int stk = Integer.parseInt(partes[3]);
				lista.add(new Productos(cod, nom, pre, stk));
			}
		} catch (IOException e) {
			
		}
	}
}
