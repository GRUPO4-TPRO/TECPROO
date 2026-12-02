package lista;import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.concurrent.Callable;

import clase.Clase_Producto;
import clase.Conexion;

public class Lista_Stock {

public void Agregar(int cod,String nom,double prec,int stock,int stockMin) {
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call PRO_INSERTAR(?,?,?,?,?)}");
		starter.setInt(1,cod);
		starter.setString(2, nom);
		starter.setDouble(3, prec);
		starter.setInt(4, stock);
		starter.setInt(5, stockMin);
		starter.executeUpdate();
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
	
}

public void Modificar(int cod,String nom,double prec,int stock,int stockMin) {
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call PRO_EDITAR(?,?,?,?,?)}");
		starter.setInt(1,cod);
		starter.setString(2,nom);
		starter.setDouble(3,prec);
		starter.setInt(4,stock);
		starter.setInt(5,stockMin);
		starter.executeUpdate();
		
	}catch (Exception e) {
		System.out.println("Error"+e);
	}
}
public void eliminar(int cod) {
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter=cnx.prepareCall("{call PRO_ELIMINAR(?)}");
		starter.setInt(1, cod);
		starter.executeUpdate();
		
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
}



public ArrayList<Clase_Producto> Listar(){
	ArrayList<Clase_Producto> Lista= new ArrayList<Clase_Producto>();
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call PRO_LISTAR()}");
		ResultSet rs= starter.executeQuery();
		Clase_Producto cp;
		while(rs.next()) {
			cp=new Clase_Producto(rs.getInt(1),rs.getString(2),rs.getDouble(3),rs.getInt(4),rs.getInt(5));
			Lista.add(cp);
		}	
		
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
	return Lista;
}
public ArrayList<Clase_Producto> Buscar(int cod) {
	ArrayList<Clase_Producto> lista=new ArrayList<Clase_Producto>();
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call buscar_pro_cod(?)}");
		starter.setInt(1, cod);
		ResultSet rs =starter.executeQuery();
		Clase_Producto cp;
		while(rs.next()) {
			cp=new Clase_Producto(rs.getInt(1),rs.getString(2),rs.getDouble(3),rs.getInt(4),rs.getInt(5));
			lista.add(cp);
		}
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
	return lista;
}



}
