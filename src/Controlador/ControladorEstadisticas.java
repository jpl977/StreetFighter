package Controlador;

import javax.swing.table.DefaultTableModel;
import Modelo.GestorDatos;
import Modelo.Personaje;
import Vista.Vista;

public class ControladorEstadisticas {

	private Vista vista;

	public ControladorEstadisticas(Vista vista) {
		this.vista = vista;
	}

	public void actualizarTabla() {
		DefaultTableModel modelo = (DefaultTableModel) vista.panelEstadisticas.tablaEstadisticas.getModel();
		modelo.setRowCount(0);
		for (Personaje p : GestorDatos.personajes) {
			int combates = p.getVictorias() + p.getDerrotas();
			Object[] fila = new Object[5];
			fila[0] = p.getNombre();
			fila[1] = combates;
			fila[2] = p.getVictorias();
			fila[3] = p.getDerrotas();
			fila[4] = p.getDanoTotal();
			modelo.addRow(fila);
		}
	}
}
