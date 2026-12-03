package Controlador;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.border.LineBorder;
import Modelo.GestorDatos;
import Modelo.Personaje;
import Vista.Vista;

public class ControladorSeleccion implements ActionListener {

	private Vista vista;
	private boolean esModoHistoria;
	private boolean eligiendoCPU;
	private int indiceSeleccionado;
	private Personaje jugadorElegido;
	private ControladorCombate controladorCombate;
	
	
	public ControladorSeleccion(Vista vista, ControladorCombate controladorCombate) {
		this.vista = vista;
		this.controladorCombate = controladorCombate;
		this.indiceSeleccionado = 0;

		for (int i = 0; i < 15; i++) {
			this.vista.panelSeleccion.botonesPersonajes[i].addActionListener(this);
		}
		this.vista.panelSeleccion.btnSeleccionar.addActionListener(this);
		this.vista.panelSeleccion.btnVolver.addActionListener(this);
	}

	public void abrirSeleccion(boolean modoHistoria) {
		this.esModoHistoria = modoHistoria;
		this.eligiendoCPU = false;
		this.jugadorElegido = null;
		this.indiceSeleccionado = 0;

		if (modoHistoria) {
			vista.panelSeleccion.lblRolSeleccion.setText("MODO HISTORIA");
		} else {
			vista.panelSeleccion.lblRolSeleccion.setText("JUGADOR");
		}

		cargarCuadricula();
		seleccionarIndice(0);
	}

	public void cargarCuadricula() {
		for (int i = 0; i < 15; i++) {
			Personaje p = GestorDatos.personajes.get(i);
			boolean disponible = !esModoHistoria || p.isDesbloqueado();
			String ruta;
			if (disponible) {
			    ruta = p.getRutaImagen();
			} else {
			    ruta = "imagenes/bloqueado.png";
			}

			ImageIcon iconoOriginal = new ImageIcon(ruta);
			Image imgEscalada = iconoOriginal.getImage().getScaledInstance(108, 130, Image.SCALE_SMOOTH);
			vista.panelSeleccion.botonesPersonajes[i].setIcon(new ImageIcon(imgEscalada));
			vista.panelSeleccion.botonesPersonajes[i].setBorder(new LineBorder(Color.DARK_GRAY, 2));
		}
	}

	private void seleccionarIndice(int indice) {
		this.indiceSeleccionado = indice;
		Personaje p = GestorDatos.personajes.get(indice);

		for (int i = 0; i < 15; i++) {
			if (i == indice) {
				vista.panelSeleccion.botonesPersonajes[i].setBorder(new LineBorder(new Color(255, 165, 0), 4));
			} else {
				vista.panelSeleccion.botonesPersonajes[i].setBorder(new LineBorder(Color.DARK_GRAY, 2));
			}
		}

		vista.panelSeleccion.lblNombreSeleccionado.setText(p.getNombre());
		vista.panelSeleccion.lblPotenciaVal.setText(String.valueOf(p.getPotencia()));
		vista.panelSeleccion.lblVelocidadVal.setText(String.valueOf(p.getVelocidad()));
		vista.panelSeleccion.lblFisicoVal.setText(String.valueOf(p.getFisico()));
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		for (int i = 0; i < 15; i++) {
			if (e.getSource() == vista.panelSeleccion.botonesPersonajes[i]) {
				Personaje p = GestorDatos.personajes.get(i);
				if (esModoHistoria && !p.isDesbloqueado()) {
					HiloError error = new HiloError(vista.panelSeleccion.lblErrorSeleccion,
						"Personaje bloqueado: derrotalo en Modo Historia para desbloquearlo.");
					error.start();
				} else {
					seleccionarIndice(i);
				}
				return;
			}
		}

		if (e.getSource() == vista.panelSeleccion.btnSeleccionar) {
			Personaje elegido = GestorDatos.personajes.get(indiceSeleccionado);

			if (!eligiendoCPU) {
				jugadorElegido = elegido;
				eligiendoCPU = true;
				vista.panelSeleccion.lblRolSeleccion.setText("RIVAL (CPU)");
				HiloError aviso = new HiloError(vista.panelSeleccion.lblErrorSeleccion,
					"Jugador elegido: " + jugadorElegido.getNombre() + ". Ahora elige al rival CPU.");
				aviso.start();
			} else {
				Personaje cpuElegido = elegido;
				vista.cardLayout.show(vista.panelContenedor, "PANEL_COMBATE");
				controladorCombate.iniciarEnfrentamiento(jugadorElegido, cpuElegido);
			}
		}

		if (e.getSource() == vista.panelSeleccion.btnVolver) {
			vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
		}
	}

}
