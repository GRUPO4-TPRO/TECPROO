
package lista;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;

import clase.Clase_Venta;
import clase.Conexion;

public class ListaVenta {
	

public void Agregar(int id_vent,int codProduc,String nom_producto ,String desc,int cantidad,double pre_uni,
		double pre_total,String dni) {
	try {
		Connection cnx= Conexion.getConexion();
		CallableStatement startar= cnx.prepareCall("{call VENTA_INSERTAR(?,?,?,?,?,?,?,?)}");
		startar.setInt(1,id_vent);	
		startar.setInt(2,codProduc);
		startar.setString(3,dni);
		startar.setString(4,nom_producto);	
		startar.setString(5,desc);	
		startar.setInt(6,cantidad);	
		startar.setDouble(7,pre_uni);	
		startar.setDouble(8,pre_total);	
		startar.executeUpdate();
		
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
}
public ArrayList<Clase_Venta> listar(){
	ArrayList<Clase_Venta> lista=new ArrayList<Clase_Venta>();
	try {
		Connection cnx= Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call VENTA_LISTAR()}");
		ResultSet rs= starter.executeQuery();
		Clase_Venta Cvent;
		while(rs.next()) {
			Cvent=new Clase_Venta(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getInt(6),rs.getDouble(7),rs.getDouble(8));
			lista.add(Cvent);
		}
		
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
	return lista;
}

public ArrayList<Clase_Venta> buscarVent(int idVent) {
	ArrayList<Clase_Venta> lista=new ArrayList<>();
	try {
		Connection cnx= Conexion.getConexion();
		CallableStatement starter= cnx.prepareCall("{call buscar_por_id_venta(?)}");
		starter.setInt(1, idVent);
		ResultSet rs= starter.executeQuery();
		Clase_Venta Cvent;
		while(rs.next()) {
			Cvent=new Clase_Venta(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getInt(6),rs.getDouble(7),rs.getDouble(8));
			lista.add(Cvent);
		}	
		
	} catch (Exception e) {
		System.out.println("Error"+e);
	}
	return lista;
}
	

public double calcularTotalVenta(int cantidad, double precioStock) {
    return cantidad * precioStock;
}

public int obtenerSiguienteIdVenta() {
    int siguienteId = 1;
    try {
        Connection cnx = Conexion.getConexion();
        CallableStatement cs = cnx.prepareCall("{call id_venta_Actual()}");
        ResultSet rs = cs.executeQuery();
        if (rs.next()) {
            int maxMasUno = rs.getInt(1);
            if (maxMasUno > 0) {
                siguienteId = maxMasUno;
            }
        }
    } catch (Exception e) {
        System.out.println("Error al obtener siguiente ID de venta: " + e);
    }
    return siguienteId;
}

}
