package clase;

public class Clase_Cliente {
	private String cod_DNI,Nombre,Apellido,correo;

	public Clase_Cliente(String cod_DNI, String nombre, String apellido, String correo) {
		this.cod_DNI = cod_DNI;
		Nombre = nombre;
		Apellido = apellido;
		this.correo = correo;
	}

	public String getCod_DNI() {
		return cod_DNI;
	}

	public void setCod_DNI(String cod_DNI) {
		this.cod_DNI = cod_DNI;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}
}
