package Controlador;

import javax.swing.JLabel;

public class HiloError extends Thread {

	private JLabel label;
	private String mensaje;

	public HiloError(JLabel label, String mensaje) {
		this.label = label;
		this.mensaje = mensaje;
	}

	@Override
	public void run() {
		try {
			label.setText(mensaje);
			label.setVisible(true);
			Thread.sleep(2500);
			label.setVisible(false);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
