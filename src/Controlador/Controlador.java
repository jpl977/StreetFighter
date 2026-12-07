package Controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Modelo.GestorDatos;
import Vista.Vista;

public class Controlador implements ActionListener {

	private Vista vista;
	private ControladorCombate controladorCombate;
	private ControladorSeleccion controladorSeleccion;
	private ControladorDescripcion controladorDescripcion;

	public Controlador(Vista vista) {
		this.vista = vista;

		this.controladorCombate = new ControladorCombate(vista);
		this.controladorSeleccion = new ControladorSeleccion(vista, controladorCombate);
		this.controladorCombate.setControladorSeleccion(controladorSeleccion);
		this.controladorDescripcion = new ControladorDescripcion(vista);

		this.vista.panelMenu.btnModoHistoria.addActionListener(this);
		this.vista.panelMenu.btnEnfrentamiento.addActionListener(this);
		this.vista.panelMenu.btnDescripcion.addActionListener(this);
		this.vista.panelMenu.btnAyuda.addActionListener(this);
		this.vista.panelMenu.comboBoxDificultad.addActionListener(this);

		this.vista.panelDescripcion.btnVolver.addActionListener(this);
		this.vista.panelAyuda.btnVolver.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.panelMenu.comboBoxDificultad) {
			GestorDatos.dificultad = vista.panelMenu.comboBoxDificultad.getSelectedItem().toString();
		}

		if (e.getSource() == vista.panelMenu.btnModoHistoria) {
			GestorDatos.resetearDesbloqueosHistoria();
			controladorSeleccion.abrirSeleccion(true);
			vista.cardLayout.show(vista.panelContenedor, "PANEL_SELECCION");
		}

		if (e.getSource() == vista.panelMenu.btnEnfrentamiento) {
			controladorSeleccion.abrirSeleccion(false);
			vista.cardLayout.show(vista.panelContenedor, "PANEL_SELECCION");
		}

		if (e.getSource() == vista.panelMenu.btnDescripcion) {
			controladorDescripcion.mostrarPersonajeSeleccionado();
			vista.cardLayout.show(vista.panelContenedor, "PANEL_DESCRIPCION");
		}

		if (e.getSource() == vista.panelMenu.btnAyuda) {
			vista.cardLayout.show(vista.panelContenedor, "PANEL_AYUDA");
		}

		if (e.getSource() == vista.panelDescripcion.btnVolver
				|| e.getSource() == vista.panelAyuda.btnVolver) {
			vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
		}
	}
}
