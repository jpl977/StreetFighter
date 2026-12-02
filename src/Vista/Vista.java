package Vista;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Vista extends JFrame {

	private static final long serialVersionUID = 1L;
	public CardLayout cardLayout;
	public JPanel panelContenedor;

	public PanelMenu panelMenu;
	public PanelDescripcion panelDescripcion;
	public PanelAyuda panelAyuda;

	public Vista() {
		setTitle("Street Fighter - Simulador de Combate");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 916, 655);
		setResizable(false);
		setLocationRelativeTo(null);

		cardLayout = new CardLayout();
		panelContenedor = new JPanel(cardLayout);
		setContentPane(panelContenedor);

		panelMenu = new PanelMenu();
		panelDescripcion = new PanelDescripcion();
		panelAyuda = new PanelAyuda();

		panelContenedor.add(panelMenu, "PANEL_MENU");
		panelContenedor.add(panelDescripcion, "PANEL_DESCRIPCION");
		panelContenedor.add(panelAyuda, "PANEL_AYUDA");
	}
}

