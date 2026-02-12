package arreglos;

import java.io.*;
import java.util.ArrayList;
import clases.Servicios;

public class ArregloServicios {
	private ArrayList<Servicios> lista;
	private final String RUTA = "servicios.txt";

	public ArregloServicios() {
		lista = new ArrayList<Servicios>();
		cargar();
	}

	public void adicionar(Servicios s) {
		lista.add(s);
		grabar();
	}

	public int tamanio() {
		return lista.size();
	}

	public Servicios obtener(int i) {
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
			return 2001;
		else
			return lista.get(lista.size() - 1).getCodServicio() + 1;
	}

	private void grabar() {
		try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA))) {
			for (Servicios s : lista)
				pw.println(s.toString());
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
				String des = partes[1];
				double pre = Double.parseDouble(partes[2]);
				lista.add(new Servicios(cod, des, pre));
			}
		} catch (IOException e) {
			
		}
	}
}
