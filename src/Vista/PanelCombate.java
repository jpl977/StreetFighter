package Vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class PanelCombate extends JPanel {

	private static final long serialVersionUID = 1L;
	public JPanel panel;

	public JLabel lblRonda;
	public JProgressBar barraVidaJugador;
	public JProgressBar barraVidaCPU;
	public JLabel lblVidaJugador;
	public JLabel lblVidaCPU;
	public JLabel lblNombreJugador;
	public JLabel lblNombreCPU;
	public JLabel lblKO;
	public JLabel lblTiempo;

	public JLabel lblFotoJugador;
	public JLabel lblKOJugador;
	public JLabel lblFotoCPU;
	public JLabel lblKOCPU;
	public JLabel lblFondo;
	public JButton btnAtacar;
	public JButton btnDefender;
	public JButton btnDescansar;

	public JLabel lblCansancioJugador;
	public JProgressBar barraCansancioJugador;
	public JLabel lblCansancioCPU;
	public JProgressBar barraCansancioCPU;
	public JLabel lblInfoCombate;
	public JButton btnVolver;

	public JPanel panelResultado;
	public JLabel lblTituloResultado;
	public JLabel lblDesbloqueo;
	public JScrollPane scrollResumen;
	public JTextArea txtResumenCombate;
	public JButton btnContinuar;

	public PanelCombate() {
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.BLACK);
		panel.setBounds(0, 0, 900, 620);
		panel.setLayout(null);
		add(panel);

		panelResultado = new JPanel();
		panelResultado.setBackground(new Color(24, 28, 38));
		panelResultado.setBorder(new LineBorder(new Color(255, 195, 0), 3));
		panelResultado.setBounds(145, 95, 610, 415);
		panelResultado.setLayout(null);
		panelResultado.setVisible(false);
		panel.add(panelResultado);

		lblTituloResultado = new JLabel("VICTORIA");
		lblTituloResultado.setHorizontalAlignment(SwingConstants.CENTER);
		lblTituloResultado.setForeground(new Color(255, 200, 0));
		lblTituloResultado.setFont(new Font("Tahoma", Font.BOLD, 28));
		lblTituloResultado.setBounds(20, 15, 570, 40);
		panelResultado.add(lblTituloResultado);

		lblDesbloqueo = new JLabel("");
		lblDesbloqueo.setHorizontalAlignment(SwingConstants.CENTER);
		lblDesbloqueo.setForeground(new Color(90, 235, 130));
		lblDesbloqueo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblDesbloqueo.setBounds(20, 58, 570, 26);
		panelResultado.add(lblDesbloqueo);

		scrollResumen = new JScrollPane();
		scrollResumen.setBounds(35, 95, 540, 235);
		panelResultado.add(scrollResumen);

		txtResumenCombate = new JTextArea();
		txtResumenCombate.setEditable(false);
		txtResumenCombate.setLineWrap(true);
		txtResumenCombate.setWrapStyleWord(true);
		txtResumenCombate.setBackground(new Color(34, 38, 50));
		txtResumenCombate.setForeground(Color.WHITE);
		txtResumenCombate.setFont(new Font("Tahoma", Font.PLAIN, 14));
		scrollResumen.setViewportView(txtResumenCombate);

		btnContinuar = new JButton("CONTINUAR");
		btnContinuar.setBackground(new Color(65, 125, 200));
		btnContinuar.setForeground(Color.WHITE);
		btnContinuar.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnContinuar.setFocusPainted(false);
		btnContinuar.setBounds(195, 348, 220, 45);
		panelResultado.add(btnContinuar);

		lblRonda = new JLabel("ENFRENTAMIENTO 1 VS 1");
		lblRonda.setHorizontalAlignment(SwingConstants.CENTER);
		lblRonda.setForeground(new Color(255, 200, 0));
		lblRonda.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblRonda.setBounds(200, 8, 500, 24);
		panel.add(lblRonda);

		barraVidaJugador = new JProgressBar(0, 100);
		barraVidaJugador.setValue(100);
		barraVidaJugador.setForeground(new Color(240, 195, 0));
		barraVidaJugador.setBackground(new Color(180, 25, 25));
		barraVidaJugador.setBorder(new LineBorder(Color.WHITE, 2));
		barraVidaJugador.setBounds(55, 42, 335, 28);
		panel.add(barraVidaJugador);

		lblKO = new JLabel("KO");
		lblKO.setHorizontalAlignment(SwingConstants.CENTER);
		lblKO.setOpaque(true);
		lblKO.setBackground(new Color(40, 45, 55));
		lblKO.setForeground(new Color(220, 35, 35));
		lblKO.setBorder(new LineBorder(Color.WHITE, 2));
		lblKO.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblKO.setBounds(405, 38, 90, 36);
		panel.add(lblKO);

		barraVidaCPU = new JProgressBar(0, 100);
		barraVidaCPU.setValue(100);
		barraVidaCPU.setForeground(new Color(240, 195, 0));
		barraVidaCPU.setBackground(new Color(180, 25, 25));
		barraVidaCPU.setBorder(new LineBorder(Color.WHITE, 2));
		barraVidaCPU.setBounds(510, 42, 335, 28);
		panel.add(barraVidaCPU);

		lblVidaJugador = new JLabel("100");
		lblVidaJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lblVidaJugador.setOpaque(true);
		lblVidaJugador.setBackground(Color.WHITE);
		lblVidaJugador.setForeground(new Color(25, 45, 90));
		lblVidaJugador.setFont(new Font("Tahoma", Font.BOLD, 26));
		lblVidaJugador.setBounds(55, 80, 75, 45);
		panel.add(lblVidaJugador);

		lblNombreJugador = new JLabel("RYU");
		lblNombreJugador.setForeground(new Color(255, 200, 0));
		lblNombreJugador.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNombreJugador.setBounds(145, 82, 230, 40);
		panel.add(lblNombreJugador);

		lblTiempo = new JLabel("60");
		lblTiempo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTiempo.setOpaque(true);
		lblTiempo.setBackground(Color.WHITE);
		lblTiempo.setForeground(new Color(200, 25, 25));
		lblTiempo.setFont(new Font("Tahoma", Font.BOLD, 26));
		lblTiempo.setBounds(415, 82, 70, 42);
		panel.add(lblTiempo);

		lblNombreCPU = new JLabel("KEN");
		lblNombreCPU.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNombreCPU.setForeground(new Color(255, 200, 0));
		lblNombreCPU.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNombreCPU.setBounds(525, 82, 230, 40);
		panel.add(lblNombreCPU);

		lblVidaCPU = new JLabel("100");
		lblVidaCPU.setHorizontalAlignment(SwingConstants.CENTER);
		lblVidaCPU.setOpaque(true);
		lblVidaCPU.setBackground(Color.WHITE);
		lblVidaCPU.setForeground(new Color(25, 45, 90));
		lblVidaCPU.setFont(new Font("Tahoma", Font.BOLD, 26));
		lblVidaCPU.setBounds(770, 80, 75, 45);
		panel.add(lblVidaCPU);

		lblKOJugador = new JLabel("");
		lblKOJugador.setBounds(95, 160, 220, 220);
		lblKOJugador.setVisible(false);
		panel.add(lblKOJugador);

		lblFotoJugador = new JLabel("");
		lblFotoJugador.setBorder(new LineBorder(Color.WHITE, 3));
		lblFotoJugador.setBounds(95, 160, 220, 220);
		panel.add(lblFotoJugador);

		lblKOCPU = new JLabel("");
		lblKOCPU.setBounds(585, 160, 220, 220);
		lblKOCPU.setVisible(false);
		panel.add(lblKOCPU);

		lblFotoCPU = new JLabel("");
		lblFotoCPU.setBorder(new LineBorder(Color.WHITE, 3));
		lblFotoCPU.setBounds(585, 160, 220, 220);
		panel.add(lblFotoCPU);

		btnAtacar = new JButton("ATACAR");
		btnAtacar.setBackground(new Color(70, 125, 195));
		btnAtacar.setForeground(Color.WHITE);
		btnAtacar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnAtacar.setFocusPainted(false);
		btnAtacar.setBounds(360, 185, 180, 48);
		panel.add(btnAtacar);

		btnDefender = new JButton("DEFENDER");
		btnDefender.setBackground(new Color(70, 125, 195));
		btnDefender.setForeground(Color.WHITE);
		btnDefender.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnDefender.setFocusPainted(false);
		btnDefender.setBounds(360, 248, 180, 48);
		panel.add(btnDefender);

		btnDescansar = new JButton("DESCANSAR");
		btnDescansar.setBackground(new Color(70, 125, 195));
		btnDescansar.setForeground(Color.WHITE);
		btnDescansar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnDescansar.setFocusPainted(false);
		btnDescansar.setBounds(360, 311, 180, 48);
		panel.add(btnDescansar);

		lblCansancioJugador = new JLabel("100");
		lblCansancioJugador.setForeground(Color.WHITE);
		lblCansancioJugador.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblCansancioJugador.setBounds(95, 415, 50, 26);
		panel.add(lblCansancioJugador);

		barraCansancioJugador = new JProgressBar(0, 100);
		barraCansancioJugador.setValue(100);
		barraCansancioJugador.setForeground(new Color(65, 150, 235));
		barraCansancioJugador.setBackground(Color.DARK_GRAY);
		barraCansancioJugador.setBounds(150, 418, 220, 20);
		panel.add(barraCansancioJugador);

		barraCansancioCPU = new JProgressBar(0, 100);
		barraCansancioCPU.setValue(100);
		barraCansancioCPU.setForeground(new Color(65, 150, 235));
		barraCansancioCPU.setBackground(Color.DARK_GRAY);
		barraCansancioCPU.setBounds(530, 418, 220, 20);
		panel.add(barraCansancioCPU);

		lblCansancioCPU = new JLabel("100");
		lblCansancioCPU.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCansancioCPU.setForeground(Color.WHITE);
		lblCansancioCPU.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblCansancioCPU.setBounds(755, 415, 50, 26);
		panel.add(lblCansancioCPU);

		lblInfoCombate = new JLabel("Elige una accion para comenzar el combate");
		lblInfoCombate.setHorizontalAlignment(SwingConstants.CENTER);
		lblInfoCombate.setForeground(new Color(235, 240, 255));
		lblInfoCombate.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblInfoCombate.setBounds(55, 465, 790, 45);
		panel.add(lblInfoCombate);

		btnVolver = new JButton("VOLVER");
		btnVolver.setBackground(new Color(200, 60, 60));
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(35, 535, 130, 40);
		panel.add(btnVolver);

		panel.setComponentZOrder(panelResultado, 0);
		
		lblFondo = new JLabel("");
		lblFondo.setBounds(0, 0, 900, 620);
		ImageIcon fondoOriginal = new ImageIcon("imagenes/fondo.png");
		Image fondoEscalado = fondoOriginal.getImage().getScaledInstance(900, 620, Image.SCALE_SMOOTH);
		lblFondo.setIcon(new ImageIcon(fondoEscalado));
		panel.add(lblFondo);
	}
}
