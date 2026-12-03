package Vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class PanelSeleccion extends JPanel {

	private static final long serialVersionUID = 1L;
	public JPanel panel;
	public JLabel lblTitulo;
	public JLabel lblRolSeleccion;
	public JButton[] botonesPersonajes;
	public JPanel panelAtributos;
	public JLabel lblNombreSeleccionado;
	public JLabel lblPotenciaTitulo;
	public JLabel lblPotenciaVal;
	public JLabel lblVelocidadTitulo;
	public JLabel lblVelocidadVal;
	public JLabel lblFisicoTitulo;
	public JLabel lblFisicoVal;
	public JButton btnSeleccionar;
	public JButton btnVolver;
	public JLabel lblErrorSeleccion;

	public JPanel panelIntroHistoria;
	public JLabel lblIntroTitulo;
	public JLabel lblIntroFoto;
	public JScrollPane scrollIntro;
	public JTextArea txtIntroHistoria;
	public JButton btnComenzarTorneo;

	public PanelSeleccion() {
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(new Color(45, 50, 62));
		panel.setBounds(0, 0, 900, 620);
		panel.setLayout(null);
		add(panel);

		panelIntroHistoria = new JPanel();
		panelIntroHistoria.setBackground(new Color(22, 26, 36));
		panelIntroHistoria.setBorder(new LineBorder(new Color(255, 195, 0), 3));
		panelIntroHistoria.setBounds(110, 95, 680, 410);
		panelIntroHistoria.setLayout(null);
		panelIntroHistoria.setVisible(false);
		panel.add(panelIntroHistoria);

		lblIntroTitulo = new JLabel("HISTORIA DEL LUCHADOR");
		lblIntroTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblIntroTitulo.setForeground(new Color(255, 200, 0));
		lblIntroTitulo.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblIntroTitulo.setBounds(20, 18, 640, 34);
		panelIntroHistoria.add(lblIntroTitulo);

		lblIntroFoto = new JLabel("");
		lblIntroFoto.setBorder(new LineBorder(Color.WHITE, 2));
		lblIntroFoto.setBounds(35, 75, 200, 220);
		panelIntroHistoria.add(lblIntroFoto);

		scrollIntro = new JScrollPane();
		scrollIntro.setBounds(260, 75, 385, 220);
		panelIntroHistoria.add(scrollIntro);

		txtIntroHistoria = new JTextArea();
		txtIntroHistoria.setEditable(false);
		txtIntroHistoria.setLineWrap(true);
		txtIntroHistoria.setWrapStyleWord(true);
		txtIntroHistoria.setBackground(new Color(35, 40, 52));
		txtIntroHistoria.setForeground(Color.WHITE);
		txtIntroHistoria.setFont(new Font("Tahoma", Font.PLAIN, 15));
		scrollIntro.setViewportView(txtIntroHistoria);

		btnComenzarTorneo = new JButton("COMENZAR COMBATES");
		btnComenzarTorneo.setBackground(new Color(40, 165, 85));
		btnComenzarTorneo.setForeground(Color.WHITE);
		btnComenzarTorneo.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnComenzarTorneo.setFocusPainted(false);
		btnComenzarTorneo.setBounds(215, 330, 250, 45);
		panelIntroHistoria.add(btnComenzarTorneo);

		lblTitulo = new JLabel("SELECCIONA PERSONAJE");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setOpaque(true);
		lblTitulo.setBackground(new Color(120, 125, 135));
		lblTitulo.setForeground(Color.BLACK);
		lblTitulo.setBorder(new LineBorder(Color.BLACK, 2));
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setBounds(35, 18, 300, 40);
		panel.add(lblTitulo);

		lblRolSeleccion = new JLabel("JUGADOR");
		lblRolSeleccion.setHorizontalAlignment(SwingConstants.CENTER);
		lblRolSeleccion.setOpaque(true);
		lblRolSeleccion.setBackground(new Color(120, 125, 135));
		lblRolSeleccion.setForeground(Color.BLACK);
		lblRolSeleccion.setBorder(new LineBorder(Color.BLACK, 2));
		lblRolSeleccion.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblRolSeleccion.setBounds(640, 18, 220, 40);
		panel.add(lblRolSeleccion);

		botonesPersonajes = new JButton[15];
		botonesPersonajes[0] = new JButton();
		botonesPersonajes[0].setBounds(35, 80, 112, 135);
		botonesPersonajes[0].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[0].setFocusPainted(false);
		botonesPersonajes[0].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[0]);

		botonesPersonajes[1] = new JButton();
		botonesPersonajes[1].setBounds(157, 80, 112, 135);
		botonesPersonajes[1].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[1].setFocusPainted(false);
		botonesPersonajes[1].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[1]);

		botonesPersonajes[2] = new JButton();
		botonesPersonajes[2].setBounds(279, 80, 112, 135);
		botonesPersonajes[2].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[2].setFocusPainted(false);
		botonesPersonajes[2].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[2]);

		botonesPersonajes[3] = new JButton();
		botonesPersonajes[3].setBounds(401, 80, 112, 135);
		botonesPersonajes[3].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[3].setFocusPainted(false);
		botonesPersonajes[3].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[3]);

		botonesPersonajes[4] = new JButton();
		botonesPersonajes[4].setBounds(523, 80, 112, 135);
		botonesPersonajes[4].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[4].setFocusPainted(false);
		botonesPersonajes[4].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[4]);


		botonesPersonajes[5] = new JButton();
		botonesPersonajes[5].setBounds(35, 227, 112, 135);
		botonesPersonajes[5].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[5].setFocusPainted(false);
		botonesPersonajes[5].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[5]);

		botonesPersonajes[6] = new JButton();
		botonesPersonajes[6].setBounds(157, 227, 112, 135);
		botonesPersonajes[6].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[6].setFocusPainted(false);
		botonesPersonajes[6].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[6]);

		botonesPersonajes[7] = new JButton();
		botonesPersonajes[7].setBounds(279, 227, 112, 135);
		botonesPersonajes[7].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[7].setFocusPainted(false);
		botonesPersonajes[7].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[7]);

		botonesPersonajes[8] = new JButton();
		botonesPersonajes[8].setBounds(401, 227, 112, 135);
		botonesPersonajes[8].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[8].setFocusPainted(false);
		botonesPersonajes[8].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[8]);

		botonesPersonajes[9] = new JButton();
		botonesPersonajes[9].setBounds(523, 227, 112, 135);
		botonesPersonajes[9].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[9].setFocusPainted(false);
		botonesPersonajes[9].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[9]);


		botonesPersonajes[10] = new JButton();
		botonesPersonajes[10].setBounds(35, 374, 112, 135);
		botonesPersonajes[10].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[10].setFocusPainted(false);
		botonesPersonajes[10].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[10]);

		botonesPersonajes[11] = new JButton();
		botonesPersonajes[11].setBounds(157, 374, 112, 135);
		botonesPersonajes[11].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[11].setFocusPainted(false);
		botonesPersonajes[11].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[11]);

		botonesPersonajes[12] = new JButton();
		botonesPersonajes[12].setBounds(279, 374, 112, 135);
		botonesPersonajes[12].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[12].setFocusPainted(false);
		botonesPersonajes[12].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[12]);

		botonesPersonajes[13] = new JButton();
		botonesPersonajes[13].setBounds(401, 374, 112, 135);
		botonesPersonajes[13].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[13].setFocusPainted(false);
		botonesPersonajes[13].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[13]);

		botonesPersonajes[14] = new JButton();
		botonesPersonajes[14].setBounds(523, 374, 112, 135);
		botonesPersonajes[14].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		botonesPersonajes[14].setFocusPainted(false);
		botonesPersonajes[14].setBackground(Color.BLACK);
		panel.add(botonesPersonajes[14]);

		panelAtributos = new JPanel();
		panelAtributos.setBackground(new Color(20, 22, 28));
		panelAtributos.setBorder(new LineBorder(new Color(255, 195, 0), 2));
		panelAtributos.setBounds(655, 80, 205, 345);
		panelAtributos.setLayout(null);
		panel.add(panelAtributos);

		lblNombreSeleccionado = new JLabel("RYU");
		lblNombreSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreSeleccionado.setForeground(new Color(255, 200, 0));
		lblNombreSeleccionado.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNombreSeleccionado.setBounds(10, 15, 185, 32);
		panelAtributos.add(lblNombreSeleccionado);

		lblPotenciaTitulo = new JLabel("POTENCIA");
		lblPotenciaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblPotenciaTitulo.setForeground(new Color(255, 195, 0));
		lblPotenciaTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblPotenciaTitulo.setBounds(10, 65, 185, 22);
		panelAtributos.add(lblPotenciaTitulo);

		lblPotenciaVal = new JLabel("30");
		lblPotenciaVal.setHorizontalAlignment(SwingConstants.CENTER);
		lblPotenciaVal.setForeground(Color.WHITE);
		lblPotenciaVal.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblPotenciaVal.setBounds(10, 90, 185, 38);
		panelAtributos.add(lblPotenciaVal);

		lblVelocidadTitulo = new JLabel("VELOCIDAD");
		lblVelocidadTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblVelocidadTitulo.setForeground(new Color(255, 195, 0));
		lblVelocidadTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblVelocidadTitulo.setBounds(10, 150, 185, 22);
		panelAtributos.add(lblVelocidadTitulo);

		lblVelocidadVal = new JLabel("29");
		lblVelocidadVal.setHorizontalAlignment(SwingConstants.CENTER);
		lblVelocidadVal.setForeground(Color.WHITE);
		lblVelocidadVal.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblVelocidadVal.setBounds(10, 175, 185, 38);
		panelAtributos.add(lblVelocidadVal);

		lblFisicoTitulo = new JLabel("FISICO");
		lblFisicoTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblFisicoTitulo.setForeground(new Color(255, 195, 0));
		lblFisicoTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblFisicoTitulo.setBounds(10, 235, 185, 22);
		panelAtributos.add(lblFisicoTitulo);

		lblFisicoVal = new JLabel("31");
		lblFisicoVal.setHorizontalAlignment(SwingConstants.CENTER);
		lblFisicoVal.setForeground(Color.WHITE);
		lblFisicoVal.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblFisicoVal.setBounds(10, 260, 185, 38);
		panelAtributos.add(lblFisicoVal);

		btnSeleccionar = new JButton("SELECCIONAR");
		btnSeleccionar.setBackground(new Color(65, 125, 200));
		btnSeleccionar.setForeground(Color.WHITE);
		btnSeleccionar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnSeleccionar.setFocusPainted(false);
		btnSeleccionar.setBounds(655, 455, 205, 55);
		panel.add(btnSeleccionar);

		btnVolver = new JButton("VOLVER");
		btnVolver.setBackground(new Color(200, 60, 60));
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(35, 535, 130, 40);
		panel.add(btnVolver);

		lblErrorSeleccion = new JLabel("");
		lblErrorSeleccion.setForeground(new Color(255, 90, 90));
		lblErrorSeleccion.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblErrorSeleccion.setBounds(190, 540, 650, 30);
		lblErrorSeleccion.setVisible(false);
		panel.add(lblErrorSeleccion);

		panel.setComponentZOrder(panelIntroHistoria, 0);
	}
}
