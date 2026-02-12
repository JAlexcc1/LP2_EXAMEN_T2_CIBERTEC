package clases;

public class Servicios {
	private int codServicio;
	private String descripcion;
	private double precio;

	public Servicios(int codServicio, String descripcion, double precio) {
		this.codServicio = codServicio;
		this.descripcion = descripcion;
		this.precio = precio;
	}

	public int getCodServicio() {
		return codServicio;
	}

	public void setCodServicio(int codServicio) {
		this.codServicio = codServicio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return codServicio + ";" + descripcion + ";" + precio;
	}
}
