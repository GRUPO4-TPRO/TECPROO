package lista;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import clase.Clase_Cliente;
import clase.Conexion;

public class Lista_Cliente {

public void insertar(String dni,String nom,String ap,String correo) {
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter=cnx.prepareCall("{call CLIENTE_INSERTAR(?,?,?,?)}");
		starter.setString(1,dni);
		starter.setString(2,nom);
		starter.setString(3,ap);
		starter.setString(4, correo);
		starter.executeUpdate();
		
	} catch (Exception e) {
		System.out.println("ERRO"+e);
	}
}

public ArrayList<Clase_Cliente> listar(){
	ArrayList<Clase_Cliente> lista=new ArrayList<Clase_Cliente>();
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call CLIENTE_LISTAR()}");
		ResultSet rs= starter.executeQuery();
		Clase_Cliente cl;
		while(rs.next()) {
			cl=new Clase_Cliente(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4));
			lista.add(cl);
		}
		
	} catch (Exception e) {
		System.out.println("ERRO"+e);
	}
	return lista;
}
public ArrayList<Clase_Cliente> buscar_cliente(String dni){
	ArrayList<Clase_Cliente> lista=new ArrayList<Clase_Cliente>();
	try {
		Connection cnx=Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call buscar_por_dni(?)}");
		starter.setString(1,dni);
		ResultSet rs= starter.executeQuery();
		Clase_Cliente cl;
		while(rs.next()) {
			cl=new Clase_Cliente(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4));
			lista.add(cl);
		}
		
	} catch (Exception e) {
		System.out.println("ERRO"+e);
	}
	return lista;
}

}

