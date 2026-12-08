package Vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class PanelMenu extends JPanel {

	private static final long serialVersionUID = 1L;
	public JPanel panel;
	public JLabel lblLogo;
	public JLabel lblSubtitulo;
	public JButton btnModoHistoria;
	public JButton btnEnfrentamiento;
	public JButton btnDescripcion;
	public JButton btnAyuda;
	public JButton btnEstadisticas;
	public JLabel lblDificultad;
	public JComboBox<String> comboBoxDificultad;

	public PanelMenu() {
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(new Color(28, 32, 42));
		panel.setBounds(0, 0, 900, 620);
		panel.setLayout(null);
		add(panel);

		lblLogo = new JLabel("");
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(420, 60, 430, 300);
		ImageIcon logoOriginal = new ImageIcon("imagenes/logo.png");
		Image logoEscalado = logoOriginal.getImage().getScaledInstance(410, 290, Image.SCALE_SMOOTH);
		lblLogo.setIcon(new ImageIcon(logoEscalado));
		panel.add(lblLogo);

		lblSubtitulo = new JLabel("SIMULADOR DE COMBATE - CAPCOM");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setForeground(new Color(200, 210, 225));
		lblSubtitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblSubtitulo.setBounds(430, 365, 410, 28);
		panel.add(lblSubtitulo);

		btnModoHistoria = new JButton("Modo HISTORIA");
		btnModoHistoria.setBackground(new Color(255, 195, 0));
		btnModoHistoria.setForeground(Color.BLACK);
		btnModoHistoria.setFont(new Font("Tahoma", Font.BOLD, 22));
		btnModoHistoria.setBorder(new LineBorder(Color.BLACK, 2));
		btnModoHistoria.setFocusPainted(false);
		btnModoHistoria.setBounds(65, 95, 310, 62);
		panel.add(btnModoHistoria);

		btnEnfrentamiento = new JButton("ENFRENTAMIENTO");
		btnEnfrentamiento.setBackground(new Color(255, 195, 0));
		btnEnfrentamiento.setForeground(Color.BLACK);
		btnEnfrentamiento.setFont(new Font("Tahoma", Font.BOLD, 22));
		btnEnfrentamiento.setBorder(new LineBorder(Color.BLACK, 2));
		btnEnfrentamiento.setFocusPainted(false);
		btnEnfrentamiento.setBounds(65, 178, 310, 62);
		panel.add(btnEnfrentamiento);

		btnDescripcion = new JButton("Descripcion de Personajes");
		btnDescripcion.setBackground(new Color(245, 185, 130));
		btnDescripcion.setForeground(Color.BLACK);
		btnDescripcion.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnDescripcion.setBorder(new LineBorder(Color.BLACK, 2));
		btnDescripcion.setFocusPainted(false);
		btnDescripcion.setBounds(65, 295, 310, 50);
		panel.add(btnDescripcion);

		btnAyuda = new JButton("Informacion o Ayuda");
		btnAyuda.setBackground(new Color(245, 185, 130));
		btnAyuda.setForeground(Color.BLACK);
		btnAyuda.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnAyuda.setBorder(new LineBorder(Color.BLACK, 2));
		btnAyuda.setFocusPainted(false);
		btnAyuda.setBounds(65, 362, 310, 50);
		panel.add(btnAyuda);

		btnEstadisticas = new JButton("Estadisticas Generales");
		btnEstadisticas.setBackground(new Color(110, 175, 230));
		btnEstadisticas.setForeground(Color.BLACK);
		btnEstadisticas.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnEstadisticas.setBorder(new LineBorder(Color.BLACK, 2));
		btnEstadisticas.setFocusPainted(false);
		btnEstadisticas.setBounds(65, 429, 310, 50);
		panel.add(btnEstadisticas);

		lblDificultad = new JLabel("Dificultad CPU:");
		lblDificultad.setForeground(Color.WHITE);
		lblDificultad.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblDificultad.setBounds(505, 425, 130, 30);
		panel.add(lblDificultad);

		comboBoxDificultad = new JComboBox<String>();
		comboBoxDificultad.setFont(new Font("Tahoma", Font.BOLD, 14));
		comboBoxDificultad.setBounds(640, 425, 140, 32);
		comboBoxDificultad.addItem("FACIL");
		comboBoxDificultad.addItem("NORMAL");
		comboBoxDificultad.addItem("DIFICIL");
		comboBoxDificultad.setSelectedItem("NORMAL");
		panel.add(comboBoxDificultad);
	}
}
