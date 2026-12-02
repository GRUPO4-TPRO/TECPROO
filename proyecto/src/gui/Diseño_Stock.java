package gui;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import clase.Clase_Producto;
import lista.ListaVenta;
import lista.Lista_Stock;

import java.awt.Font;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.awt.event.MouseEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class Diseño_Stock extends JFrame implements ActionListener, MouseListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtCod;
	private JLabel lblNewLabel;
	private JTextField txtNom;
	private JTextField txtPre;
	private JTextField txtStock;
	private JLabel lblNombre;
	private JLabel lblPrecio;
	private JLabel lblStock;
	private JButton btnlista;
	private JButton btnAdicion;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public Diseño_Stock(Lista_Stock le,ListaVenta lisV) {
		setTitle("Registro de Mantenimiento del Inventario");
		
		this.le =le;
	    this.lisV =lisV;
	    
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 595, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			txtCod = new JTextField();
			txtCod.setBounds(123, 31, 96, 18);
			contentPane.add(txtCod);
			txtCod.setColumns(10);
		}
		{
			lblNewLabel = new JLabel("Codigo");
			lblNewLabel.setBounds(25, 34, 80, 12);
			contentPane.add(lblNewLabel);
		}
		{
			txtNom = new JTextField();
			txtNom.setColumns(10);
			txtNom.setBounds(123, 61, 96, 18);
			contentPane.add(txtNom);
		}
		{
			txtPre = new JTextField();
			txtPre.setColumns(10);
			txtPre.setBounds(123, 91, 96, 18);
			contentPane.add(txtPre);
		}
		{
			txtStock = new JTextField();
			txtStock.setColumns(10);
			txtStock.setBounds(336, 31, 96, 18);
			contentPane.add(txtStock);
		}
		{
			lblNombre = new JLabel("Nombre");
			lblNombre.setBounds(25, 58, 80, 12);
			contentPane.add(lblNombre);
		}
		{
			lblPrecio = new JLabel("Precio");
			lblPrecio.setBounds(25, 87, 80, 12);
			contentPane.add(lblPrecio);
		}
		{
			lblStock = new JLabel("Stock");
			lblStock.setBounds(247, 34, 71, 12);
			contentPane.add(lblStock);
		}
		{
			btnlista = new JButton("Listar");
			btnlista.addActionListener(this);
			btnlista.setBounds(12, 127, 84, 29);
			contentPane.add(btnlista);
		}
		{
			btnAdicion = new JButton("Adicionar");
			btnAdicion.addActionListener(this);
			btnAdicion.setBounds(108, 126, 111, 31);
			contentPane.add(btnAdicion);
		}
		
		{
			btnBuscar = new JButton("<html><center>Buscar</center></html>");
			btnBuscar.addActionListener(this);
			btnBuscar.setBounds(330, 126, 80, 31);
			contentPane.add(btnBuscar);
		}
		{
			btnModificar = new JButton("<html><center>Modificar</center></html>");
			btnModificar.addActionListener(this);
			btnModificar.setBounds(234, 126, 84, 31);
			contentPane.add(btnModificar);
		}
		{
			btnEliminar = new JButton("<html><center>Eliminar\r\n</center></html>");
			btnEliminar.addActionListener(this);
			btnEliminar.setBounds(422, 126, 84, 31);
			contentPane.add(btnEliminar);
		}
		{
			lblStockMinimo = new JLabel("Stock Minimo");
			lblStockMinimo.setBounds(237, 64, 96, 12);
			contentPane.add(lblStockMinimo);
		}
		{
			txtStockMin = new JTextField();
			txtStockMin.setColumns(10);
			txtStockMin.setBounds(336, 61, 96, 18);
			contentPane.add(txtStockMin);
		}
		{
			btninformedeStock = new JButton("<html><center>Informe<br>de stock</center></html>");
			btninformedeStock.addActionListener(this);
			btninformedeStock.setBounds(297, 414, 119, 45);
			contentPane.add(btninformedeStock);
		}
		{
			btnirAReportarventas = new JButton("<html><center>Reportar<br>ventas</center></html>");
			btnirAReportarventas.addActionListener(this);
			btnirAReportarventas.setBounds(440, 412, 128, 48);
			contentPane.add(btnirAReportarventas);
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(12, 169, 556, 231);
			contentPane.add(scrollPane);
			{
				txtS = new JTable();
				txtS.addMouseListener(this);
				scrollPane.setViewportView(txtS);
			}
			modelostock=new DefaultTableModel();
			modelostock.addColumn("CODIGO");
			modelostock.addColumn("NOMBRE");
			modelostock.addColumn("PRECIO");
			modelostock.addColumn("STOCK");
			modelostock.addColumn("STOCK_MINIMO");
			
			txtS.setModel(modelostock);
		}
		{
			lblCantProduc = new JLabel("Cantidad de productos:\r\n");
			lblCantProduc.setFont(new Font("Tahoma", Font.PLAIN, 16));
			lblCantProduc.setBounds(7, 429, 178, 31);
			contentPane.add(lblCantProduc);
		}
		{
			btnlimpiarcuadros = new JButton("<html><center>Limpiar<br>cuadros</center></html>");
			btnlimpiarcuadros.addActionListener(this);
			btnlimpiarcuadros.setBounds(460, 32, 96, 35);
			contentPane.add(btnlimpiarcuadros);
		}
		{
			menuBar = new JMenuBar();
			menuBar.setBounds(0, 0, 581, 22);
			contentPane.add(menuBar);
			{
				mnNewMenu = new JMenu("File");
				menuBar.add(mnNewMenu);
				{
					mntmNewMenuItem = new JMenuItem("Salir a la ventana principal");
					mntmNewMenuItem.addActionListener(this);
					mnNewMenu.add(mntmNewMenuItem);
				}
			}
			{
				mnNewMenu_1 = new JMenu("Programadores");
				menuBar.add(mnNewMenu_1);
				{
					mntmNewMenuItem_1 = new JMenuItem("Acerca de nosotros");
					mntmNewMenuItem_1.addActionListener(this);
					mnNewMenu_1.add(mntmNewMenuItem_1);
				}
			}
		}
		MostrarList();
	}
	Lista_Stock le;
	ListaVenta lisV;
	
	private JButton btnBuscar;
	private JButton btnModificar;
	private JButton btnEliminar;
	private JLabel lblStockMinimo;
	private JTextField txtStockMin;
	private JButton btninformedeStock;
	private JButton btnirAReportarventas;
	private JScrollPane scrollPane;
	private JTable txtS;
	private DefaultTableModel modelostock;
	private JLabel lblCantProduc;
	private JButton btnlimpiarcuadros;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenu mnNewMenu_1;
	private JMenuItem mntmNewMenuItem;
	private JMenuItem mntmNewMenuItem_1;
	
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmNewMenuItem) {
			do_mntmNewMenuItem_actionPerformed(e);
		}
		if (e.getSource() == mntmNewMenuItem_1) {
			do_mntmNewMenuItem_1_actionPerformed(e);
		}
		if (e.getSource() == btnlimpiarcuadros) {
			do_btnlimpiarcuadros_actionPerformed(e);
		}
		if (e.getSource() == btnirAReportarventas) {
			do_btnirAReportarventas_actionPerformed(e);
		}
		if (e.getSource() == btninformedeStock) {
			do_btninformedeStock_actionPerformed(e);
		}
		if (e.getSource() == btnEliminar) {
			do_btnEliminar_actionPerformed(e);
		}
		if (e.getSource() == btnModificar) {
			do_btnModificar_actionPerformed(e);
		}
		if (e.getSource() == btnBuscar) {
			do_btnBuscar_actionPerformed(e);
		}
		if (e.getSource() == btnAdicion) {
			do_btnAdicion_actionPerformed(e);
		}
		if (e.getSource() == btnlista) {
			do_btnlista_actionPerformed(e);
		}
	}
	
	protected void do_btnlista_actionPerformed(ActionEvent e) {
		modelostock.setRowCount(0);
		MostrarList();
		
	}
	protected void do_btnAdicion_actionPerformed(ActionEvent e) {
		
		
		if(txtCod.getText().trim().isEmpty()|| txtNom.getText().trim().isEmpty()||txtPre.getText().trim().isEmpty()
				||txtStock.getText().trim().isEmpty()||txtStockMin.getText().trim().isEmpty()){
			JOptionPane.showMessageDialog(this,"Debes ingresa los datos correspondientes","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
		}
		else {
			try {
				int codigo=Integer.parseInt(txtCod.getText());
				double precio= Double.parseDouble(txtPre.getText());
				int stock=Integer.parseInt(txtStock.getText());
				int stockmin=Integer.parseInt(txtStockMin.getText());
				ArrayList<Clase_Producto> encontrados = le.Buscar(codigo);
				
				// PRECIO NO NEGATIVO
				if(precio < 0) {
					JOptionPane.showMessageDialog(this, "El precio no puede ser negativo.");
					return;
				} 
				// STOCK DEBE SER MAYOR AL STOCK MINIMO
				else if(stock < stockmin) {
					JOptionPane.showMessageDialog(this, "El stock debe ser mayor o igual al stock mínimo.");
					return;
				}
				
				if (!encontrados.isEmpty()) {
				    JOptionPane.showMessageDialog(this, "Ya existe el codigo");
				} else {
				    le.Agregar(codigo, txtNom.getText().trim(), precio, stock, stockmin);
				    ArrayList<Clase_Producto> listaActualizada = le.Listar();
				    lblCantProduc.setText("Cantidad de productos:" + listaActualizada.size());
				    modelostock.setRowCount(0);
				    MostrarList();
				}
			}
			catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Necesitas ingresar los datos según su tipo (Código, Precio, Stock y Stock Mínimo deben ser numéricos).", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
	        }
		}
		txtCod.setText("");
		txtNom.setText("");
		txtPre.setText("");
		txtStock.setText("");
		txtStockMin.setText("");
	}
	protected void do_btnBuscar_actionPerformed(ActionEvent e) {
		
		if(txtCod.getText().trim().isEmpty()==true) {
			JOptionPane.showMessageDialog(this,"se debe ingresar un codigo para buscar.","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
		}
		else {
			try {
				ArrayList<Clase_Producto> encontrados = le.Buscar(Integer.parseInt(txtCod.getText().trim()));
				if (!encontrados.isEmpty()) {
				    Clase_Producto p = encontrados.get(0);
				    JOptionPane.showMessageDialog(this, "Producto encontrado \n"
				            + "CODIGO:" + p.get_cod() + "\n" + "NOMBRE:" + p.get_nom() + "\n" + "PRECIO:" + p.get_precio() + "\n" + "STOCK:" + p.get_stock());
				} else {
				    JOptionPane.showMessageDialog(this, "No existe este codigo registrado");
				}
			}
			catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Se necesita un codgio valido para poder buscar", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
	        }
			
		}
		txtCod.setText("");
		
	}
	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		if(txtCod.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this,"Necesitas el Codigo para Modificar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
		}
		else if(txtNom.getText().trim().isEmpty()||txtPre.getText().trim().isEmpty()||txtStock.getText().trim().isEmpty()||
				txtStockMin.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this,"Debes ingresar los demas datos","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);	
		}
		else {
			int cod = Integer.parseInt(txtCod.getText().trim());
			ArrayList<Clase_Producto> encontrados = le.Buscar(cod);

			if (!encontrados.isEmpty()) {
			    String nom = txtNom.getText().trim();
			    double pre = Double.parseDouble(txtPre.getText().trim());
			    int stck = Integer.parseInt(txtStock.getText().trim());
			    int stckMin = Integer.parseInt(txtStockMin.getText().trim());
			    
			    // PRECIO NO NEGATIVO
				if(pre < 0) {
					JOptionPane.showMessageDialog(this, "El precio no puede ser negativo.");
					return;
				} 
			    
			    le.Modificar(cod, nom, pre, stck, stckMin);
			    JOptionPane.showMessageDialog(this, "Producto modificado");
			    modelostock.setRowCount(0);
			    MostrarList();
			} else {
			    JOptionPane.showMessageDialog(this, "No existe este codigo a modificar");
			}
		}
		
	}
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		if(txtCod.getText().trim().isEmpty()==true) {
			JOptionPane.showMessageDialog(this,"Necesitas el Codigo para eliminar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
		}
		else {
			int cod = Integer.parseInt(txtCod.getText().trim());
			ArrayList<Clase_Producto> encontrados = le.Buscar(cod);

			if (!encontrados.isEmpty()) {
			    le.eliminar(cod);
			    JOptionPane.showMessageDialog(this, "Producto eliminado");
			    txtCod.setText("");
			    txtNom.setText("");
			    txtPre.setText("");
			    txtStock.setText("");
			    txtStockMin.setText("");
			    modelostock.setRowCount(0);
			    MostrarList();
			} else {
			    JOptionPane.showMessageDialog(this, "No existe este codigo a eliminar");
			}
		}
	}
	protected void do_btninformedeStock_actionPerformed(ActionEvent e) {
		modelostock.setRowCount(0);
	    modelostock.setColumnCount(0); 
	    modelostock.addColumn("productos que contienen menos del stock minimo");
	    
	    for (Clase_Producto p : le.Listar()) {
	        if (p.get_stock() <= p.get_stockMin()) {
	        	 String mensaje = "Se esta acabando el stock de: " + p.get_nom() + " | stock disponible: " + p.get_stock();
		            modelostock.addRow(new Object[]{ mensaje });
	        }
	    }
	           
	            
	}
	protected void do_btnirAReportarventas_actionPerformed(ActionEvent e) {
		Diseno_venta Dventa=new Diseno_venta(le,lisV);
		Dventa.setVisible(true);
		
		this.dispose();
	}
	public void MostrarList() {
		modelostock.setRowCount(0);
	    modelostock.setColumnCount(0);
	    
	    modelostock.addColumn("CODIGO");
	    modelostock.addColumn("NOMBRE");
	    modelostock.addColumn("PRECIO");
	    modelostock.addColumn("STOCK");
	    modelostock.addColumn("STOCK_MINIMO");
	    ArrayList<Clase_Producto> lista = le.Listar();
	    for (Clase_Producto p : lista) {
	        if (p != null) {
	            Object[] fila = {
	                p.get_cod(),
	                p.get_nom(),
	                p.get_precio(),
	                p.get_stock(),
	                p.get_stockMin()
	            };
	            modelostock.addRow(fila);
	        }
	    }
			
			lblCantProduc.setText("Cantidad de productos:"+lista.size());
	}
	
	public void mouseClicked(MouseEvent e) {
		if (e.getSource() == txtS) {
			do_txtS_mouseClicked(e);
		}
	}
	public void mouseEntered(MouseEvent e) {
	}
	public void mouseExited(MouseEvent e) {
	}
	public void mousePressed(MouseEvent e) {
	}
	public void mouseReleased(MouseEvent e) {
	}
	protected void do_txtS_mouseClicked(MouseEvent e) {
		int fila= txtS.getSelectedRow();
		txtCod.setText(String.valueOf(txtS.getValueAt(fila,0)));
		txtNom.setText(String.valueOf(txtS.getValueAt(fila,1)));
		txtPre.setText(String.valueOf(txtS.getValueAt(fila,2)));
		txtStock.setText(String.valueOf(txtS.getValueAt(fila,3)));
		txtStockMin.setText(String.valueOf(txtS.getValueAt(fila, 4)));
	}
	protected void do_btnlimpiarcuadros_actionPerformed(ActionEvent e) {
		txtCod.setText("");
		txtNom.setText("");
		txtPre.setText("");
		txtStock.setText("");
		txtStockMin.setText("");
	}
	protected void do_mntmNewMenuItem_1_actionPerformed(ActionEvent e) {
		Info_Programadores ip=new Info_Programadores(le, lisV);
		ip.setVisible(true);
		this.dispose();
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		Diseño_Ventana_Principal DVP= new Diseño_Ventana_Principal(le, lisV);
		DVP.setVisible(true);
		this.dispose();
	}
}

