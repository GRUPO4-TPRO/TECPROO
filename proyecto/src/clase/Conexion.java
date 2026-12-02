package clase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	public static Connection getConexion() {
		Connection cnx= null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Drive Encontrado");
			cnx=DriverManager.getConnection("jdbc:mysql://localhost:3306/BD_INVENTARIO_VENTA_FERRETERIA_2026","root","waza"); //cambiar contra
			System.out.println("Base de datos conectada");
		} catch (Exception e) {
			System.out.println("Error: "+e);
		}
		return cnx;
	}
    public static void main(String[] args) {
        getConexion();
    }
}
