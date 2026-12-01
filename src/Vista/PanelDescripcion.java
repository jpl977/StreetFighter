package Vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class PanelDescripcion extends JPanel {

	private static final long serialVersionUID = 1L;
	public JPanel panel;
	public JComboBox<String> comboBoxPersonajes;
	public JButton btnMostrar;
	public JLabel lblNombre;
	public JLabel lblNacionalidad;
	public JLabel lblEdad;
	public JLabel lblEstatura;
	public JLabel lblPeso;
	public JPanel panelStats;
	public JLabel lblPotenciaTitulo;
	public JLabel lblPotenciaVal;
	public JLabel lblVelocidadTitulo;
	public JLabel lblVelocidadVal;
	public JLabel lblFisicoTitulo;
	public JLabel lblFisicoVal;
	public JLabel lblDescripcionTitulo;
	public JScrollPane scrollDescripcion;
	public JTextArea txtDescripcion;
	public JLabel lblFoto;
	public JButton btnVolver;

	public PanelDescripcion() {
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.BLACK);
		panel.setBounds(0, 0, 900, 620);
		panel.setLayout(null);
		add(panel);

		comboBoxPersonajes = new JComboBox<String>();
		comboBoxPersonajes.setFont(new Font("Tahoma", Font.BOLD, 16));
		comboBoxPersonajes.setBounds(45, 35, 250, 38);
		panel.add(comboBoxPersonajes);

		btnMostrar = new JButton("Mostrar");
		btnMostrar.setBackground(new Color(70, 125, 195));
		btnMostrar.setForeground(Color.WHITE);
		btnMostrar.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnMostrar.setFocusPainted(false);
		btnMostrar.setBounds(320, 35, 130, 38);
		panel.add(btnMostrar);

		lblNombre = new JLabel("Nombre: RYU");
		lblNombre.setForeground(new Color(255, 200, 0));
		lblNombre.setFont(new Font("Tahoma", Font.BOLD, 26));
		lblNombre.setBounds(45, 100, 480, 35);
		panel.add(lblNombre);

		lblNacionalidad = new JLabel("Nacionalidad: JAPON");
		lblNacionalidad.setForeground(Color.WHITE);
		lblNacionalidad.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNacionalidad.setBounds(45, 148, 480, 28);
		panel.add(lblNacionalidad);

		lblEdad = new JLabel("Edad: 26");
		lblEdad.setForeground(new Color(255, 200, 0));
		lblEdad.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblEdad.setBounds(45, 188, 130, 28);
		panel.add(lblEdad);

		lblEstatura = new JLabel("Estatura: 1,75 m");
		lblEstatura.setForeground(new Color(255, 200, 0));
		lblEstatura.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblEstatura.setBounds(185, 188, 185, 28);
		panel.add(lblEstatura);

		lblPeso = new JLabel("Peso: 85 kg");
		lblPeso.setForeground(new Color(255, 200, 0));
		lblPeso.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblPeso.setBounds(380, 188, 160, 28);
		panel.add(lblPeso);

		panelStats = new JPanel();
		panelStats.setBackground(new Color(35, 38, 46));
		panelStats.setBorder(new LineBorder(Color.GRAY, 2));
		panelStats.setBounds(45, 238, 450, 105);
		panelStats.setLayout(null);
		panel.add(panelStats);

		lblPotenciaTitulo = new JLabel("POTENCIA");
		lblPotenciaTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblPotenciaTitulo.setForeground(new Color(255, 200, 0));
		lblPotenciaTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblPotenciaTitulo.setBounds(10, 14, 135, 24);
		panelStats.add(lblPotenciaTitulo);

		lblPotenciaVal = new JLabel("30");
		lblPotenciaVal.setHorizontalAlignment(SwingConstants.CENTER);
		lblPotenciaVal.setForeground(Color.WHITE);
		lblPotenciaVal.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblPotenciaVal.setBounds(10, 45, 135, 42);
		panelStats.add(lblPotenciaVal);

		lblVelocidadTitulo = new JLabel("VELOCIDAD");
		lblVelocidadTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblVelocidadTitulo.setForeground(new Color(255, 200, 0));
		lblVelocidadTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblVelocidadTitulo.setBounds(155, 14, 140, 24);
		panelStats.add(lblVelocidadTitulo);

		lblVelocidadVal = new JLabel("29");
		lblVelocidadVal.setHorizontalAlignment(SwingConstants.CENTER);
		lblVelocidadVal.setForeground(Color.WHITE);
		lblVelocidadVal.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblVelocidadVal.setBounds(155, 45, 140, 42);
		panelStats.add(lblVelocidadVal);

		lblFisicoTitulo = new JLabel("FISICO");
		lblFisicoTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblFisicoTitulo.setForeground(new Color(255, 200, 0));
		lblFisicoTitulo.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblFisicoTitulo.setBounds(305, 14, 135, 24);
		panelStats.add(lblFisicoTitulo);

		lblFisicoVal = new JLabel("31");
		lblFisicoVal.setHorizontalAlignment(SwingConstants.CENTER);
		lblFisicoVal.setForeground(Color.WHITE);
		lblFisicoVal.setFont(new Font("Tahoma", Font.BOLD, 32));
		lblFisicoVal.setBounds(305, 45, 135, 42);
		panelStats.add(lblFisicoVal);

		lblDescripcionTitulo = new JLabel("Descripcion:");
		lblDescripcionTitulo.setForeground(new Color(255, 200, 0));
		lblDescripcionTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblDescripcionTitulo.setBounds(45, 365, 150, 28);
		panel.add(lblDescripcionTitulo);

		scrollDescripcion = new JScrollPane();
		scrollDescripcion.setBounds(45, 400, 480, 135);
		panel.add(scrollDescripcion);

		txtDescripcion = new JTextArea();
		txtDescripcion.setEditable(false);
		txtDescripcion.setLineWrap(true);
		txtDescripcion.setWrapStyleWord(true);
		txtDescripcion.setBackground(new Color(28, 30, 38));
		txtDescripcion.setForeground(Color.WHITE);
		txtDescripcion.setFont(new Font("Tahoma", Font.PLAIN, 15));
		scrollDescripcion.setViewportView(txtDescripcion);

		lblFoto = new JLabel("");
		lblFoto.setBorder(new LineBorder(new Color(255, 200, 0), 4));
		lblFoto.setBounds(570, 50, 270, 300);
		panel.add(lblFoto);

		btnVolver = new JButton("Atras");
		btnVolver.setBackground(new Color(220, 200, 120));
		btnVolver.setForeground(Color.BLACK);
		btnVolver.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(610, 480, 190, 50);
		panel.add(btnVolver);
	}
}
