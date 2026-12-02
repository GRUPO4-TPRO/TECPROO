package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import clase.Clase_Venta;
import lista.ListaVenta;
import lista.Lista_Stock;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class Diseño_historialVentas extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JScrollPane scrollPane;
	private JTable txtS;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenu mnNewMenu_1;
	private JMenuItem mntmNewMenuItem;
	private JMenuItem mntmNewMenuItem_1;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the dialog.
	 */
	public Diseño_historialVentas() {
		setBounds(100, 100, 546, 439);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			scrollPane = new JScrollPane();
			scrollPane.setBounds(10, 54, 512, 244);
			contentPanel.add(scrollPane);
			{
				txtS = new JTable();
				scrollPane.setViewportView(txtS);
			}
			modelo = new DefaultTableModel();
			modelo.addColumn("ID_VENTA");
			modelo.addColumn("COD_PRODUCTO");
			modelo.addColumn("DNI_CLIENTE");
			modelo.addColumn("NOM_PRODUCTO");
			modelo.addColumn("DESCRIPCION");
			modelo.addColumn("CANTIDAD");
			modelo.addColumn("PRE_UNITARIO");
			modelo.addColumn("PRE_TOTAL");
			txtS.setModel(modelo);
		}
		{
			lblNewLabel = new JLabel("Historial Ventas");
			lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
			lblNewLabel.setBounds(171, 10, 186, 34);
			contentPanel.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("Venta Total: S/");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
			lblNewLabel_1.setBounds(10, 323, 374, 27);
			contentPanel.add(lblNewLabel_1);
		}
		{
			btnNewButton = new JButton("<html><center>ir al registro<br>de ventas</center></html>");
			btnNewButton.addActionListener(this);
			btnNewButton.setBounds(412, 308, 110, 42);
			contentPanel.add(btnNewButton);
		}
		{
			menuBar = new JMenuBar();
			setJMenuBar(menuBar);
			{
				mnNewMenu = new JMenu("File");
				menuBar.add(mnNewMenu);
				{
					mntmNewMenuItem_1 = new JMenuItem("Salir a la ventana principal");
					mntmNewMenuItem_1.addActionListener(this);
					mnNewMenu.add(mntmNewMenuItem_1);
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
		listar();
	}
	
	private DefaultTableModel modelo;
	ListaVenta lv= new ListaVenta();
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
		if (e.getSource() == mntmNewMenuItem_1) {
			do_mntmNewMenuItem_1_actionPerformed(e);
		}
		if (e.getSource() == mntmNewMenuItem) {
			do_mntmNewMenuItem_actionPerformed(e);
		}
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		Lista_Stock stock = new Lista_Stock();
        ListaVenta ventas = new ListaVenta();
		Info_Programadores ip = new Info_Programadores(stock,ventas);
		ip.setVisible(true);
		this.dispose();
	}
	protected void do_mntmNewMenuItem_1_actionPerformed(ActionEvent e) {
		Lista_Stock stock = new Lista_Stock();
        ListaVenta ventas = new ListaVenta();
        Diseño_Ventana_Principal DVP= new Diseño_Ventana_Principal(stock, ventas);
        DVP.setVisible(true);
        this.dispose();
	}
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		Lista_Stock stock = new Lista_Stock();
        ListaVenta ventas = new ListaVenta();
		Diseno_venta dv= new Diseno_venta(stock,ventas);
		dv.setVisible(true);
		this.dispose();
	}
	public void listar() {
		modelo.setRowCount(0);
		double totalGeneral = 0;

		ArrayList<Clase_Venta> lista = lv.listar();
		for (Clase_Venta v : lista) {
			Object[] fila = {
				v.getId_venta(),
				v.getId_codProducto(),
				v.getId_DNIcliente(),
				v.getNom_producto(),
				v.getDescripcion(),
				v.getCantidad(),
				v.getPre_unitario(),
				v.getPre_total()
			};
			modelo.addRow(fila);
			totalGeneral += v.getPre_total();
		}

		lblNewLabel_1.setText("Venta Total: S/ " + totalGeneral);
	}
	
}
