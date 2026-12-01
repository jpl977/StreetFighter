package Controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.Vista;

public class Controlador implements ActionListener {

	private Vista vista;
	private ControladorDescripcion controladorDescripcion;

	public Controlador(Vista vista) {
		this.vista = vista;

		this.controladorDescripcion = new ControladorDescripcion(vista);

		this.vista.panelMenu.btnDescripcion.addActionListener(this);

		this.vista.panelDescripcion.btnVolver.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.panelMenu.btnDescripcion) {
			controladorDescripcion.mostrarPersonajeSeleccionado();
			vista.cardLayout.show(vista.panelContenedor, "PANEL_DESCRIPCION");
		}

		if (e.getSource() == vista.panelDescripcion.btnVolver) {
			vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
		}
	}
}
