package clases;

public class Productos {
	private int codProducto;
	private String nombre;
	private double precio;
	private int stock;
	
	public Productos(int codProducto, String nombre, double precio, int stock) {
		this.codProducto = codProducto;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

	public int getCodProducto() {
		return codProducto;
	}

	public void setCodProducto(int codProducto) {
		this.codProducto = codProducto;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return codProducto + ";" + nombre + ";" + precio + ";" + stock;
	}
}
