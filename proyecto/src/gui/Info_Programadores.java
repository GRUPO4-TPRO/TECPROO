package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import lista.ListaVenta;
import lista.Lista_Stock;

import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class Info_Programadores extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenuItem mntmNewMenuItem;
	private JMenu mnNewMenu_1;
	private JMenuItem mntmNewMenuItem_1;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the dialog.
	 */
	public Info_Programadores(Lista_Stock ls, ListaVenta lv) {
		this.ls=ls;
		this.lv=lv;
		setBounds(100, 100, 761, 716);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			lblNewLabel = new JLabel("<html><center> Nombre: Geronimo Galadiel<br>Apellido: Mosqueta Rojas<br>Formacion: Estudia en la UPN 6to ciclo<br>correo:geronimoxdlol@gmail.com</center></html>\r\n");
			lblNewLabel.setBounds(185, 100, 183, 77);
			contentPanel.add(lblNewLabel);
		}
		{
			menuBar = new JMenuBar();
			menuBar.setBounds(0, 0, 663, 22);
			contentPanel.add(menuBar);
			{
				mnNewMenu = new JMenu("File");
				menuBar.add(mnNewMenu);
				{
					mntmNewMenuItem = new JMenuItem("Salir a la ventana principal\r\n");
					mntmNewMenuItem.addActionListener(this);
					mnNewMenu.add(mntmNewMenuItem);
				}
			}
			{
				mnNewMenu_1 = new JMenu("Programadores");
				menuBar.add(mnNewMenu_1);
				{
					mntmNewMenuItem_1 = new JMenuItem("Acerca de nosotros");
					mnNewMenu_1.add(mntmNewMenuItem_1);
				}
			}
		}
		{
			lblNewLabel_5 = new JLabel("");
			lblNewLabel_5.setIcon(new ImageIcon(Info_Programadores.class.getResource("/Imagen/gero.jpg")));
			lblNewLabel_5.setBounds(24, 37, 151, 208);
			contentPanel.add(lblNewLabel_5);
		}
		{
			lblNewLabel_6 = new JLabel("");
			lblNewLabel_6.setIcon(new ImageIcon(Info_Programadores.class.getResource("/Imagen/felipe.jpg")));
			lblNewLabel_6.setBounds(24, 270, 145, 169);
			contentPanel.add(lblNewLabel_6);
		}
		{
			lblNewLabel_7 = new JLabel("");
			lblNewLabel_7.setIcon(new ImageIcon(Info_Programadores.class.getResource("/Imagen/anthony.jpg")));
			lblNewLabel_7.setBounds(24, 462, 151, 176);
			contentPanel.add(lblNewLabel_7);
		}
		{
			lblNewLabel_8 = new JLabel("");
			lblNewLabel_8.setIcon(new ImageIcon(Info_Programadores.class.getResource("/Imagen/israel.jpg")));
			lblNewLabel_8.setBounds(382, 50, 151, 195);
			contentPanel.add(lblNewLabel_8);
		}
		{
			lblNewLabel_9 = new JLabel("");
			lblNewLabel_9.setIcon(new ImageIcon(Info_Programadores.class.getResource("/Imagen/jeremy.jpg")));
			lblNewLabel_9.setBounds(388, 270, 145, 176);
			contentPanel.add(lblNewLabel_9);
		}
		{
			lblNewLabel_10 = new JLabel("");
			lblNewLabel_10.setIcon(new ImageIcon(Info_Programadores.class.getResource("/Imagen/juanpablo.jpg")));
			lblNewLabel_10.setBounds(388, 462, 145, 176);
			contentPanel.add(lblNewLabel_10);
		}
		{
			lblNombreFelipeLucianoapellidosoriano = new JLabel("<html><center> Nombre: Felipe Luciano<br>Apellido:Soriano Salguedo<br>Formacion: Estudia en la UPN 5to ciclo<br>correo:xxxxxxxxxxx@gmail.com</center></html>\r\n");
			lblNombreFelipeLucianoapellidosoriano.setBounds(189, 306, 183, 77);
			contentPanel.add(lblNombreFelipeLucianoapellidosoriano);
		}
		{
			lblNombreAnthonyAaronapellidomartell = new JLabel("<html><center> Nombre: Anthony Aaron<br>Apellido:Martell Rengifo<br>Formacion: Estudia en la UPN 5to ciclo<br>correo:xxxxxxxxxxx@gmail.com</center></html>\r\n");
			lblNombreAnthonyAaronapellidomartell.setBounds(189, 501, 183, 77);
			contentPanel.add(lblNombreAnthonyAaronapellidomartell);
		}
		{
			lblNombreIsraelEleazarapellidoaparcana = new JLabel("<html><center> Nombre: Israel Eleazar<br>Apellido:Aparcana Zuñiga<br>Formacion: Estudia en la UPN 5to ciclo<br>correo:xxxxxxxxxxx@gmail.com</center></html>\r\n");
			lblNombreIsraelEleazarapellidoaparcana.setBounds(554, 100, 183, 77);
			contentPanel.add(lblNombreIsraelEleazarapellidoaparcana);
		}
		{
			lblNombreJeremyAugustoapellidopacora = new JLabel("<html><center> Nombre: Jeremy Augusto<br>Apellido:Pacora Poma<br>Formacion: Estudia en la UPN 5to ciclo<br>correo:xxxxxxxxxxx@gmail.com</center></html>\r\n");
			lblNombreJeremyAugustoapellidopacora.setBounds(554, 306, 183, 77);
			contentPanel.add(lblNombreJeremyAugustoapellidopacora);
		}
		{
			lblNombreJuanPabloapellidonunja = new JLabel("<html><center> Nombre: Juan Pablo<br>Apellido:Nunja Guerrero<br>Formacion: Estudia en la UPN 5to ciclo<br>correo:xxxxxxxxxxx@gmail.com</center></html>\r\n");
			lblNombreJuanPabloapellidonunja.setBounds(554, 513, 183, 77);
			contentPanel.add(lblNombreJuanPabloapellidonunja);
		}
	}
	private Lista_Stock ls;
	private ListaVenta lv;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	private JLabel lblNewLabel_7;
	private JLabel lblNewLabel_8;
	private JLabel lblNewLabel_9;
	private JLabel lblNewLabel_10;
	private JLabel lblNombreFelipeLucianoapellidosoriano;
	private JLabel lblNombreAnthonyAaronapellidomartell;
	private JLabel lblNombreIsraelEleazarapellidoaparcana;
	private JLabel lblNombreJeremyAugustoapellidopacora;
	private JLabel lblNombreJuanPabloapellidonunja;
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmNewMenuItem) {
			do_mntmNewMenuItem_actionPerformed(e);
		}
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		Diseño_Ventana_Principal prin=new Diseño_Ventana_Principal(ls,lv);
		prin.setVisible(true);
		
		this.dispose();
	}
}

