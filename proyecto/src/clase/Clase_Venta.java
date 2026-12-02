package clase;

public class Clase_Venta {
	private int id_venta;
	private int id_codProducto;
	private String id_DNIcliente;
	private String nom_producto;
	private String Descripcion;
	private int cantidad;
	private double pre_unitario;
	private double pre_total;
	public Clase_Venta(int id_venta, int id_codProducto, String id_DNIcliente, String nom_producto, String descripcion,
			int cantidad, double pre_unitario, double pre_total) {
		this.id_venta = id_venta;
		this.id_codProducto = id_codProducto;
		this.id_DNIcliente = id_DNIcliente;
		this.nom_producto = nom_producto;
		Descripcion = descripcion;
		this.cantidad = cantidad;
		this.pre_unitario = pre_unitario;
		this.pre_total = pre_total;
	}
	public int getId_venta() {
		return id_venta;
	}
	public void setId_venta(int id_venta) {
		this.id_venta = id_venta;
	}
	public int getId_codProducto() {
		return id_codProducto;
	}
	public void setId_codProducto(int id_codProducto) {
		this.id_codProducto = id_codProducto;
	}
	public String getId_DNIcliente() {
		return id_DNIcliente;
	}
	public void setId_DNIcliente(String id_DNIcliente) {
		this.id_DNIcliente = id_DNIcliente;
	}
	public String getNom_producto() {
		return nom_producto;
	}
	public void setNom_producto(String nom_producto) {
		this.nom_producto = nom_producto;
	}
	public String getDescripcion() {
		return Descripcion;
	}
	public void setDescripcion(String descripcion) {
		Descripcion = descripcion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public double getPre_unitario() {
		return pre_unitario;
	}
	public void setPre_unitario(double pre_unitario) {
		this.pre_unitario = pre_unitario;
	}
	public double getPre_total() {
		return pre_total;
	}
	public void setPre_total(double pre_total) {
		this.pre_total = pre_total;
	}
	
	
	
	

}
