package Controlador;

import Vista.Vista;

public class HiloTemporizador extends Thread {

	private Vista vista;
	private ControladorCombate controladorCombate;
	private boolean activo;
	private int segundos;

	public HiloTemporizador(Vista vista, ControladorCombate controladorCombate) {
		this.vista = vista;
		this.controladorCombate = controladorCombate;
		this.activo = true;
		this.segundos = 60;
	}

	public void detener() {
		this.activo = false;
	}

	@Override
	public void run() {
		vista.panelCombate.lblTiempo.setText(String.valueOf(segundos));
		while (activo && segundos > 0) {
			try {
				Thread.sleep(1000);
				if (!activo) {
					return;
				}
				segundos--;
				vista.panelCombate.lblTiempo.setText(String.valueOf(segundos));
			} catch (InterruptedException e) {
				return;
			}
		}
		if (activo && segundos == 0) {
			controladorCombate.finalizarPorTiempo();
		}
	}
}
