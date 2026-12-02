package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import clase.Clase_Cliente;
import clase.Clase_Producto;
import clase.Clase_Venta;
import lista.ListaVenta;
import lista.Lista_Cliente;
import lista.Lista_Stock;

import javax.swing.JComboBox;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.awt.event.ItemEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class Diseno_venta extends JFrame implements ActionListener, ItemListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel lblCliente;
	private JLabel lblNewLabel_2;
	private JTextField txtCliente;
	private JTextField txtDescrip;
	private JButton btnNewButton;
	private JLabel lblNewLabel_1;
	private JTextField txtCantidad;

	/**
	 * Launch the application.
	 */
	
	/**
	 * Create the frame.
	 */
	public Diseno_venta(Lista_Stock le,ListaVenta lisV) {
		setTitle("Registro de Ventas\r\n");
		this.le=le;
		this.lisV=lisV;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 649, 535);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			lblNewLabel = new JLabel("<html><center>Nombre<br>Producto</center></html>");
			lblNewLabel.setBounds(21, 80, 65, 29);
			contentPane.add(lblNewLabel);
		}
		{
			lblCliente = new JLabel("DNI Cliente");
			lblCliente.setBounds(336, 50, 56, 12);
			contentPane.add(lblCliente);
		}
		{
			lblNewLabel_2 = new JLabel("<html><center>Descripcion<br>del producto</center></html>");
			lblNewLabel_2.setBounds(21, 189, 77, 52);
			contentPane.add(lblNewLabel_2);
		}
		{
			txtCliente = new JTextField();
			txtCliente.setColumns(10);
			txtCliente.setBounds(402, 47, 166, 18);
			contentPane.add(txtCliente);
		}
		{
			txtDescrip = new JTextField();
			txtDescrip.setColumns(10);
			txtDescrip.setBounds(103, 199, 199, 18);
			contentPane.add(txtDescrip);
		}
		{
			btnNewButton = new JButton("Ingresar");
			btnNewButton.addActionListener(this);
			btnNewButton.setBounds(336, 191, 232, 35);
			contentPane.add(btnNewButton);
		}
		{
			lblNewLabel_1 = new JLabel("Cantidad");
			lblNewLabel_1.setBounds(21, 166, 65, 15);
			contentPane.add(lblNewLabel_1);
		}
		{
			txtCantidad = new JTextField();
			txtCantidad.setColumns(10);
			txtCantidad.setBounds(103, 163, 199, 18);
			contentPane.add(txtCantidad);
		}
		
		{
			btnirAEl = new JButton("<html><center>mantenimiento<br>del inventario</center></html>");
			btnirAEl.addActionListener(this);
			btnirAEl.setBounds(240, 428, 111, 44);
			contentPane.add(btnirAEl);
		}

		{
			lblTotal = new JLabel("IMPORTE TOTAL: S/ ");
			lblTotal.setFont(new Font("Tahoma", Font.PLAIN, 17));
			lblTotal.setBackground(new Color(240, 240, 240));
			lblTotal.setForeground(new Color(0, 0, 0));
			lblTotal.setBounds(21, 468, 354, 20);
			contentPane.add(lblTotal);
		}
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 245, 558, 173);
			contentPane.add(scrollPane);
			{
				txtS = new JTable();
				scrollPane.setViewportView(txtS);
				
			}
			modeloVentas = new DefaultTableModel();
			modeloVentas.addColumn("ID_VENTA");
			modeloVentas.addColumn("PRODUCTO");
			modeloVentas.addColumn("CODIGO");
			modeloVentas.addColumn("DNI_CLIENTE");
			modeloVentas.addColumn("DESCRIPCION");
			modeloVentas.addColumn("CANTIDAD");
			modeloVentas.addColumn("PREC_UNI");
			modeloVentas.addColumn("TOTAL");
			

			txtS.setModel(modeloVentas);
		}
		{
			lblNewLabel_3 = new JLabel("ID_venta");
			lblNewLabel_3.setBounds(21, 47, 77, 18);
			contentPane.add(lblNewLabel_3);
		}
		{
			txtIdVent = new JTextField();
			txtIdVent.setEditable(false);
			txtIdVent.setBounds(103, 50, 199, 18);
			contentPane.add(txtIdVent);
			txtIdVent.setColumns(10);
		}
		{
			combi = new JComboBox();
			combi.addItemListener(this);
			combi.setBounds(103, 84, 199, 20);
			contentPane.add(combi);
		}
		{
			txtCod = new JTextField();
			txtCod.setColumns(10);
			txtCod.setBounds(103, 125, 199, 18);
			contentPane.add(txtCod);
		}
		{
			lblcodigoproducto = new JLabel("<html><center>Codigo<br>Producto</center></html>");
			lblcodigoproducto.setBounds(21, 120, 46, 29);
			contentPane.add(lblcodigoproducto);
		}
		{
			btnNewButton_1 = new JButton("Buscar cliente\r\n");
			btnNewButton_1.addActionListener(this);
			btnNewButton_1.setBounds(336, 72, 232, 20);
			contentPane.add(btnNewButton_1);
		}
		{
			lblNombre = new JLabel("Nombre\r\n");
			lblNombre.setBounds(336, 102, 46, 12);
			contentPane.add(lblNombre);
		}
		{
			lblApellido = new JLabel("Apellido");
			lblApellido.setBounds(336, 139, 46, 12);
			contentPane.add(lblApellido);
		}
		{
			lblCorreo = new JLabel("Correo");
			lblCorreo.setBounds(336, 166, 40, 12);
			contentPane.add(lblCorreo);
		}
		{
			txtNom_cliente = new JTextField();
			txtNom_cliente.setEditable(false);
			txtNom_cliente.setColumns(10);
			txtNom_cliente.setBounds(402, 99, 166, 18);
			contentPane.add(txtNom_cliente);
		}
		{
			txtAp_cliente = new JTextField();
			txtAp_cliente.setEditable(false);
			txtAp_cliente.setColumns(10);
			txtAp_cliente.setBounds(402, 136, 166, 18);
			contentPane.add(txtAp_cliente);
		}
		{
			txtCorreo_cliente = new JTextField();
			txtCorreo_cliente.setEditable(false);
			txtCorreo_cliente.setColumns(10);
			txtCorreo_cliente.setBounds(402, 163, 166, 18);
			contentPane.add(txtCorreo_cliente);
		}
		{
			btnNewButton_2 = new JButton("Limpiar");
			btnNewButton_2.addActionListener(this);
			btnNewButton_2.setBounds(485, 428, 83, 44);
			contentPane.add(btnNewButton_2);
		}
		{
			menuBar = new JMenuBar();
			menuBar.setBounds(2, 0, 633, 22);
			contentPane.add(menuBar);
			{
				mnNewMenu = new JMenu("File");
				menuBar.add(mnNewMenu);
				{
					mntmSalirALa = new JMenuItem("Salir a la ventana principal");
					mntmSalirALa.addActionListener(this);
					mnNewMenu.add(mntmSalirALa);
				}
			}
			{
				mnNewMenu_1 = new JMenu("Programadores");
				menuBar.add(mnNewMenu_1);
				{
					mntmNewMenuItem = new JMenuItem("Acerca de nosotros");
					mntmNewMenuItem.addActionListener(this);
					mnNewMenu_1.add(mntmNewMenuItem);
				}
			}
		}
		llenar_combo();
		txtIdVent.setText(String.valueOf(lisV.obtenerSiguienteIdVenta()));
		{
			btnNewButton_3 = new JButton("<html><center>ir al historial<br>de ventas</center></html>");
			btnNewButton_3.addActionListener(this);
			btnNewButton_3.setBounds(361, 428, 114, 44);
			contentPane.add(btnNewButton_3);
		}
	}
	double totalVentasSesion = 0;
	Lista_Stock le;
	ListaVenta lisV;
	Lista_Cliente lisC=new Lista_Cliente();
	private JButton btnirAEl;
	private JLabel lblTotal;
	private JScrollPane scrollPane;
	private JTable txtS;
	private DefaultTableModel modeloVentas;
	private JLabel lblNewLabel_3;
	private JTextField txtIdVent;
	private JComboBox combi;
	private JTextField txtCod;
	private JLabel lblcodigoproducto;
	private JButton btnNewButton_1;
	private JLabel lblNombre;
	private JLabel lblApellido;
	private JLabel lblCorreo;
	private JTextField txtNom_cliente;
	private JTextField txtAp_cliente;
	private JTextField txtCorreo_cliente;
	private JButton btnNewButton_2;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenu mnNewMenu_1;
	private JMenuItem mntmSalirALa;
	private JMenuItem mntmNewMenuItem;
	private JButton btnNewButton_3;
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_3) {
			do_btnNewButton_3_actionPerformed(e);
		}
		if (e.getSource() == mntmSalirALa) {
			do_mntmSalirALa_actionPerformed(e);
		}
		if (e.getSource() == mntmNewMenuItem) {
			do_mntmNewMenuItem_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton_1) {
			do_btnNewButton_1_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton_2) {
			do_btnNewButton_2_actionPerformed(e);
		}
		if (e.getSource() == btnirAEl) {
			do_btnirAEl_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		
		if(txtIdVent.getText().trim().isEmpty()||combi.getSelectedItem().toString()==null||txtCod.getText().trim().isEmpty()||
				txtCliente.getText().trim().isEmpty()||txtDescrip.getText().trim().isEmpty()||txtCantidad.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this,"se necesita registrar todos los datos","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
		}
		else {
			try {
	            String combo = combi.getSelectedItem().toString();
	            int codProduc = Integer.parseInt(txtCod.getText().trim());
	            int idVent = Integer.parseInt(txtIdVent.getText().trim());
	            int cant = Integer.parseInt(txtCantidad.getText().trim());
	            ArrayList<Clase_Producto> prodEncontrados = le.Buscar(codProduc);
	            ArrayList<Clase_Venta> ventEncontradas = lisV.buscarVent(idVent);
	            
	            if (prodEncontrados.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "El codigo del producto no existe (cod: " + codProduc + ")");
	            } else if (!ventEncontradas.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "El id de la venta ya esta registrado (id: " + idVent + ")");
	            } else {
	                Clase_Producto p = prodEncontrados.get(0);

	                if (cant > p.get_stock()) {
	                    JOptionPane.showMessageDialog(this, "cantidad insuficiente en el stock \n"
	                            + "stock actual: " + p.get_stock() + " " + p.get_nom());
	                } else {
	                	
	                    int nuevoStock = p.get_stock() - cant;
	                    le.Modificar(p.get_cod(), p.get_nom(), p.get_precio(), nuevoStock, p.get_stockMin());

	                    double total = lisV.calcularTotalVenta(cant, p.get_precio());

	                    lisV.Agregar(idVent, codProduc, combo, txtDescrip.getText().trim(),
	                            cant, p.get_precio(), total, txtCliente.getText().trim());
	                    Object[] fila = {
	                    	    idVent,
	                    	    combo,
	                    	    codProduc,
	                    	    txtCliente.getText().trim(),
	                    	    txtDescrip.getText().trim(),
	                    	    cant,
	                    	    p.get_precio(),
	                    	    total
	                    	};
	                    	modeloVentas.addRow(fila);
	                    	
	                    	totalVentasSesion += total;
	                    	lblTotal.setText("IMPORTE TOTAL: S/ " + totalVentasSesion);
	                    	
	                    	txtIdVent.setText(String.valueOf(lisV.obtenerSiguienteIdVenta()));
	                    txtDescrip.setText("");
	                    txtCantidad.setText("");
	                    txtCod.setText("");
	                }
	            }
	        } catch (NumberFormatException ex) {
	            JOptionPane.showMessageDialog(this, "Ingresa valores numericos validos en ID, Codigo y Cantidad", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
	        }
		}
		
		
	}
	protected void do_btnirAEl_actionPerformed(ActionEvent e) {
		Diseño_Stock Vstock=new Diseño_Stock(le,lisV);
		Vstock.setVisible(true);
		this.dispose();
	}
	
	public void itemStateChanged(ItemEvent e) {
		if (e.getSource() == combi) {
			do_combi_itemStateChanged(e);
		}
	}
	protected void do_combi_itemStateChanged(ItemEvent e) {
		
	}
	public void llenar_combo() {
		combi.removeAllItems();
	    ArrayList<Clase_Producto> listaProductos = le.Listar();
	    for (Clase_Producto cp : listaProductos) {
	        combi.addItem(cp.get_cod() + "-" + cp.get_nom());
	    }
		
	}
	protected void do_btnNewButton_2_actionPerformed(ActionEvent e) {
		txtIdVent.setText("");
        txtDescrip.setText("");
        txtCantidad.setText("");
        txtCod.setText("");
        txtCliente.setText("");
        txtNom_cliente.setText("");
        txtAp_cliente.setText("");
        txtCorreo_cliente.setText("");
        modeloVentas.setRowCount(0);
	}
	protected void do_btnNewButton_1_actionPerformed(ActionEvent e) {
		if(txtCliente.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this,"Necesitas ingresar el DNI para poder buscar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
		}
		else {
			ArrayList<Clase_Cliente> cl= lisC.buscar_cliente(txtCliente.getText());
			if(txtCliente.getText().trim().length()<8||txtCliente.getText().trim().length()>8) {
				JOptionPane.showMessageDialog(this, "El DNI ingresado tiene mas o menos caracteres de lo necesario (debe tener 8 digitos)", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
			}
			else {
				if(!cl.isEmpty()) {
					Clase_Cliente client=cl.get(0);
					txtNom_cliente.setText(client.getNombre());
					txtAp_cliente.setText(client.getApellido());
					txtCorreo_cliente.setText(client.getCorreo());
				
				}
				else {
					JOptionPane.showMessageDialog(this,"No se ha encontrado el DNI por favor ingrese al cliente");
					Diseño_Cliente dc=new Diseño_Cliente();
					dc.setVisible(true);
					this.dispose();
				}
				
			}
			
		}
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		Info_Programadores ip=new Info_Programadores(le, lisV);
		ip.setVisible(true);
		this.dispose();
				
	}
	protected void do_mntmSalirALa_actionPerformed(ActionEvent e) {
		Diseño_Ventana_Principal DVP=new Diseño_Ventana_Principal(le, lisV);
		DVP.setVisible(true);
		this.dispose();
	}
	protected void do_btnNewButton_3_actionPerformed(ActionEvent e) {
		Diseño_historialVentas dhv=new Diseño_historialVentas();
		dhv.setVisible(true);
		this.dispose();
	}
}

