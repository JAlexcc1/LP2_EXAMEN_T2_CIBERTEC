package clases;

public class Cliente {
	private int codCliente;
	private String nombres;
	private String apellidos;
	private String dni;
	private String celular;

	public Cliente(int codCliente, String nombres, String apellidos, String dni, String celular) {
		this.codCliente = codCliente;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.dni = dni;
		this.celular = celular;
	}

	// Getters y Setters
	public int getCodCliente() {
		return codCliente;
	}

	public void setCodCliente(int codCliente) {
		this.codCliente = codCliente;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	@Override
	public String toString() {
		return codCliente + ";" + nombres + ";" + apellidos + ";" + dni + ";" + celular;
	}
}
