package Controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Vista.Vista;

public class Controlador implements ActionListener {

	private Vista vista;
	private ControladorDescripcion controladorDescripcion;
	private ControladorSeleccion controladorSeleccion;
	private ControladorCombate controladorCombate;

	public Controlador(Vista vista) {
		this.vista = vista;

		this.controladorCombate = new ControladorCombate(vista);
		this.controladorDescripcion = new ControladorDescripcion(vista);
		this.controladorSeleccion = new ControladorSeleccion(vista, controladorCombate);

		this.vista.panelMenu.btnDescripcion.addActionListener(this);
		this.vista.panelMenu.btnAyuda.addActionListener(this);

		this.vista.panelDescripcion.btnVolver.addActionListener(this);
		this.vista.panelAyuda.btnVolver.addActionListener(this);
		
		this.vista.panelMenu.btnEnfrentamiento.addActionListener(this);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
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
		
		if(e.getSource() == vista.panelMenu.btnEnfrentamiento) {
			controladorSeleccion.abrirSeleccion(false);
			vista.cardLayout.show(vista.panelContenedor, "PANEL_SELECCION");
		}
	}
}