package Controlador;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import Modelo.GestorDatos;
import Modelo.Personaje;
import Vista.Vista;

public class ControladorDescripcion implements ActionListener {

	private Vista vista;

	public ControladorDescripcion(Vista vista) {
		this.vista = vista;
		this.vista.panelDescripcion.btnMostrar.addActionListener(this);

		cargarCombo();
		mostrarPersonajeSeleccionado();
	}

	public void cargarCombo() {
		vista.panelDescripcion.comboBoxPersonajes.removeAllItems();
		for (Personaje p : GestorDatos.personajes) {
			vista.panelDescripcion.comboBoxPersonajes.addItem(p.getNombre());
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.panelDescripcion.btnMostrar) {
			mostrarPersonajeSeleccionado();
		}
	}

	public void mostrarPersonajeSeleccionado() {
		Object seleccion = vista.panelDescripcion.comboBoxPersonajes.getSelectedItem();
		if (seleccion == null) {
			return;
		}
		Personaje p = GestorDatos.buscarPorNombre(seleccion.toString());
		if (p != null) {
			vista.panelDescripcion.lblNombre.setText("Nombre: " + p.getNombre());
			vista.panelDescripcion.lblNacionalidad.setText("Nacionalidad: " + p.getNacionalidad());
			vista.panelDescripcion.lblEdad.setText("Edad: " + p.getEdad());
			vista.panelDescripcion.lblEstatura.setText("Estatura: " + p.getEstatura());
			vista.panelDescripcion.lblPeso.setText("Peso: " + p.getPeso());
			vista.panelDescripcion.lblPotenciaVal.setText(String.valueOf(p.getPotencia()));
			vista.panelDescripcion.lblVelocidadVal.setText(String.valueOf(p.getVelocidad()));
			vista.panelDescripcion.lblFisicoVal.setText(String.valueOf(p.getFisico()));
			vista.panelDescripcion.txtDescripcion.setText(p.getDescripcion());

			ImageIcon iconoOriginal = new ImageIcon(p.getRutaImagen());
			Image imgEscalada = iconoOriginal.getImage().getScaledInstance(270, 300, Image.SCALE_SMOOTH);
			vista.panelDescripcion.lblFoto.setIcon(new ImageIcon(imgEscalada));
		}
	}
}
