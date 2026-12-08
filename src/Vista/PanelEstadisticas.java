package Vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PanelEstadisticas extends JPanel {

	private static final long serialVersionUID = 1L;
	public JPanel panel;
	public JLabel lblTitulo;
	public JScrollPane scrollPane;
	public JTable tablaEstadisticas;
	public JButton btnVolver;

	public PanelEstadisticas() {
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(new Color(32, 36, 48));
		panel.setBounds(0, 0, 900, 620);
		panel.setLayout(null);
		add(panel);

		lblTitulo = new JLabel("ESTADISTICAS GENERALES DE LUCHADORES");
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblTitulo.setBounds(40, 20, 650, 35);
		panel.add(lblTitulo);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(40, 75, 815, 430);
		panel.add(scrollPane);

		tablaEstadisticas = new JTable();
		tablaEstadisticas.setRowHeight(24);
		tablaEstadisticas.setFont(new Font("Tahoma", Font.PLAIN, 14));
		String[] columnas = {"Luchador", "Combates", "Victorias", "Derrotas", "Dano Total Realizado"};
		DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
		tablaEstadisticas.setModel(modelo);
		tablaEstadisticas.setDefaultEditor(Object.class, null);
		scrollPane.setViewportView(tablaEstadisticas);

		btnVolver = new JButton("VOLVER");
		btnVolver.setBackground(new Color(200, 60, 60));
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(40, 530, 150, 42);
		panel.add(btnVolver);
	}
}
