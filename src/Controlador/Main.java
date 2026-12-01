package Controlador;

import Modelo.GestorDatos;
import Vista.Vista;

public class Main {

	public static void main(String[] args) {
		GestorDatos.cargarPersonajes();
		Vista vista = new Vista();
		new Controlador(vista);
		vista.setVisible(true);
	}
}