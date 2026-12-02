package gui;


import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import clase.Clase_Cliente;
import lista.ListaVenta;
import lista.Lista_Cliente;
import lista.Lista_Stock;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class Diseño_Cliente extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtDNI;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtCorreo;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the dialog.
	 */
	public Diseño_Cliente() {
		setTitle("Registro del cliente");
		setBounds(100, 100, 327, 338);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("DNI\r\n");
			lblNewLabel.setBounds(29, 89, 75, 12);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblNombre = new JLabel("Nombre");
			lblNombre.setBounds(29, 111, 75, 12);
			contentPanel.add(lblNombre);
		}
		{
			JLabel lblApellido = new JLabel("Apellido");
			lblApellido.setBounds(29, 142, 75, 12);
			contentPanel.add(lblApellido);
		}
		{
			JLabel lblCorreo = new JLabel("Correo");
			lblCorreo.setBounds(29, 170, 75, 12);
			contentPanel.add(lblCorreo);
		}
		{
			txtDNI = new JTextField();
			txtDNI.setBounds(122, 86, 148, 18);
			contentPanel.add(txtDNI);
			txtDNI.setColumns(10);
		}
		{
			txtNombre = new JTextField();
			txtNombre.setColumns(10);
			txtNombre.setBounds(122, 108, 148, 18);
			contentPanel.add(txtNombre);
		}
		{
			txtApellido = new JTextField();
			txtApellido.setColumns(10);
			txtApellido.setBounds(122, 139, 148, 18);
			contentPanel.add(txtApellido);
		}
		{
			txtCorreo = new JTextField();
			txtCorreo.setColumns(10);
			txtCorreo.setBounds(122, 167, 148, 18);
			contentPanel.add(txtCorreo);
		}
		{
			btnNewButton = new JButton("Registrar");
			btnNewButton.addActionListener(this);
			btnNewButton.setBounds(50, 217, 203, 36);
			contentPanel.add(btnNewButton);
		}
		{
			lblRegistroDelCliente = new JLabel("Registro del Cliente\r\n");
			lblRegistroDelCliente.setFont(new Font("Tahoma", Font.PLAIN, 20));
			lblRegistroDelCliente.setBounds(50, 34, 203, 44);
			contentPanel.add(lblRegistroDelCliente);
		}
		{
			menuBar = new JMenuBar();
			menuBar.setBounds(0, 0, 391, 22);
			contentPanel.add(menuBar);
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
	}
	Lista_Cliente cl=new Lista_Cliente();
	private JLabel lblRegistroDelCliente;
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
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		if (txtDNI.getText().trim().isEmpty()
	            || txtNombre.getText().trim().isEmpty()
	            || txtApellido.getText().trim().isEmpty()
	            || txtCorreo.getText().trim().isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Se necesita registrar todos los datos", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
	    } else {
	    	try {
	            String dni = txtDNI.getText().trim();
	            String nombre = txtNombre.getText().trim();
	            String apellido = txtApellido.getText().trim();
	            String correo = txtCorreo.getText().trim();
	            if(dni.length() < 8 || dni.length() > 8) {
	            	JOptionPane.showMessageDialog(this, "El DNI ingresado tiene mas o menos caracteres de lo necesario (debe tener 8 digitos)", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
	            	txtDNI.setText("");
	            }
	            else {
	            	ArrayList<Clase_Cliente> encontrados = cl.buscar_cliente(dni);
		            if (!encontrados.isEmpty()) {
		                JOptionPane.showMessageDialog(this, "Ya existe el DNI");
		            } else {
		                cl.insertar(dni, nombre, apellido, correo);
		                JOptionPane.showMessageDialog(this, "Cliente registrado correctamente");
		                Lista_Stock stock = new Lista_Stock();
		                ListaVenta ventas = new ListaVenta();
		                Diseno_venta dv=new Diseno_venta(stock,ventas);
		                dv.setVisible(true);
		                this.dispose();
		            }
	            }
	        } catch (Exception ex) {
	            JOptionPane.showMessageDialog(this, "Necesitas ingresar los datos según su tipo (DNI,NOMBRE,APELLIDO y CORRE) deben ser texto).", "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
	        }
	    	
	    }
		
		
	}
	protected void do_mntmNewMenuItem_1_actionPerformed(ActionEvent e) {
		 Lista_Stock stock = new Lista_Stock();
         ListaVenta ventas = new ListaVenta();
		Info_Programadores ip=new Info_Programadores(stock,ventas);
		ip.setVisible(true);
		this.dispose();
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		Lista_Stock stock = new Lista_Stock();
        ListaVenta ventas = new ListaVenta();
       Diseño_Ventana_Principal DVP=new Diseño_Ventana_Principal(stock, ventas);
       this.dispose();
	}
}

