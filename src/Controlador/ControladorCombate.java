package Controlador;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JProgressBar;
import Modelo.Personaje;
import Vista.Vista;

public class ControladorCombate implements ActionListener {

	private Vista vista;
	private Random random;

	private Personaje jugador;
	private Personaje cpu;
	private int vidaJugador;
	private int cansancioJugador;
	private int vidaCPU;
	private int cansancioCPU;

	private boolean combateTerminado;

	public ControladorCombate(Vista vista) {
		this.vista = vista;
		this.random = new Random();

		this.vista.panelCombate.btnAtacar.addActionListener(this);
		this.vista.panelCombate.btnDefender.addActionListener(this);
		this.vista.panelCombate.btnDescansar.addActionListener(this);
		this.vista.panelCombate.btnContinuar.addActionListener(this);
		this.vista.panelCombate.btnVolver.addActionListener(this);

		ImageIcon iconoKO = new ImageIcon("imagenes/ko.png");
		Image imgKO = iconoKO.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH);
		vista.panelCombate.lblKOJugador.setIcon(new ImageIcon(imgKO));
		vista.panelCombate.lblKOCPU.setIcon(new ImageIcon(imgKO));
	}

	public void iniciarEnfrentamiento(Personaje jugador, Personaje cpu) {
		this.jugador = jugador;
		this.cpu = cpu;
		vista.panelCombate.lblRonda.setText("ENFRENTAMIENTO 1 VS 1");
		prepararCombate();
	}

	private void prepararCombate() {
		this.vidaJugador = 100;
		this.cansancioJugador = 100;
		this.vidaCPU = 100;
		this.cansancioCPU = 100;
		this.combateTerminado = false;

		vista.panelCombate.panelResultado.setVisible(false);
		vista.panelCombate.lblKOJugador.setVisible(false);
		vista.panelCombate.lblKOCPU.setVisible(false);
		habilitarBotonesCombate(true);

		vista.panelCombate.lblNombreJugador.setText(jugador.getNombre());
		vista.panelCombate.lblNombreCPU.setText(cpu.getNombre());

		vista.panelCombate.lblFotoJugador.setIcon(new ImageIcon(jugador.getRutaGif()));
		vista.panelCombate.lblFotoCPU.setIcon(new ImageIcon(cpu.getRutaGif()));

		vista.panelCombate.lblInfoCombate.setText("Combate iniciado: " + jugador.getNombre() + " vs " + cpu.getNombre());
		actualizarMarcadores();
	}

	private void habilitarBotonesCombate(boolean estado) {
		vista.panelCombate.btnAtacar.setEnabled(estado);
		vista.panelCombate.btnDefender.setEnabled(estado);
		vista.panelCombate.btnDescansar.setEnabled(estado);
		
		vista.panelCombate.btnAtacar.setVisible(estado);
		vista.panelCombate.btnDefender.setVisible(estado);
		vista.panelCombate.btnDescansar.setVisible(estado);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.panelCombate.btnAtacar) {
			ejecutarTurno("ATACAR");
		}
		if (e.getSource() == vista.panelCombate.btnDefender) {
			ejecutarTurno("DEFENDER");
		}
		if (e.getSource() == vista.panelCombate.btnDescansar) {
			ejecutarTurno("DESCANSAR");
		}
		if (e.getSource() == vista.panelCombate.btnContinuar) {
			procesarContinuar();
		}
		if (e.getSource() == vista.panelCombate.btnVolver) {
			vista.panelCombate.panelResultado.setVisible(false);
			vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
		}
	}

	private int valorAleatorioAtributo(int atributo) {
	    int min = atributo / 2;
	    if (atributo % 2 != 0) {
	        min = min + 1;
	    }
	    int rango = atributo - min + 1;
	    return min + random.nextInt(rango);
	}
	private String elegirAccionCPU() {
		int tirada = random.nextInt(3);
		if (tirada == 0) return "ATACAR";
		if (tirada == 1) return "DEFENDER";
		return "DESCANSAR";
	}

	private void ejecutarTurno(String accionJugador) {
		if (combateTerminado == true) {
			return;
		}

		String accionCPU = elegirAccionCPU();

		int valJugador = 0;
		boolean jugadorFallo = false;

		if (accionJugador.equals("ATACAR")) {
			valJugador = valorAleatorioAtributo(jugador.getPotencia());
			if (valJugador > cansancioJugador) {
				jugadorFallo = true;
				valJugador = 0;
			} else {
				cansancioJugador = cansancioJugador - valJugador;
			}

		} else if (accionJugador.equals("DEFENDER")) {
			valJugador = valorAleatorioAtributo(jugador.getVelocidad());
			int coste = valJugador / 2;
			if (valJugador % 2 != 0) {
				coste = coste + 1;
			}
			if (coste > cansancioJugador) {
				jugadorFallo = true;
				valJugador = 0;
			} else {
				cansancioJugador = cansancioJugador - coste;
			}

		} else {
			valJugador = valorAleatorioAtributo(jugador.getFisico());
			cansancioJugador = cansancioJugador + valJugador;
			if (cansancioJugador > 100) {
				cansancioJugador = 100;
			}
		}

		int valCPU = 0;
		boolean cpuFallo = false;

		if (accionCPU.equals("ATACAR")) {
			valCPU = valorAleatorioAtributo(cpu.getPotencia());
			if (valCPU > cansancioCPU) {
				cpuFallo = true;
				valCPU = 0;
			} else {
				cansancioCPU = cansancioCPU - valCPU;
			}

		} else if (accionCPU.equals("DEFENDER")) {
			valCPU = valorAleatorioAtributo(cpu.getVelocidad());
			int coste = valCPU / 2;
			if (valCPU % 2 != 0) {
				coste = coste + 1;
			}
			if (coste > cansancioCPU) {
				cpuFallo = true;
				valCPU = 0;
			} else {
				cansancioCPU = cansancioCPU - coste;
			}

		} else {
			valCPU = valorAleatorioAtributo(cpu.getFisico());
			cansancioCPU = cansancioCPU + valCPU;
			if (cansancioCPU > 100) {
				cansancioCPU = 100;
			}
		}

		int danoACPU = 0;
		int danoAJugador = 0;

		if (accionJugador.equals("ATACAR") && jugadorFallo == false) {
			if (accionCPU.equals("DEFENDER") && cpuFallo == false) {
				if (valJugador > valCPU) {
					danoACPU = valJugador - valCPU;
				}
			} else {
				danoACPU = valJugador;
			}
		}

		if (accionCPU.equals("ATACAR") && cpuFallo == false) {
			if (accionJugador.equals("DEFENDER") && jugadorFallo == false) {
				if (valCPU > valJugador) {
					danoAJugador = valCPU - valJugador;
				}
			} else {
				danoAJugador = valCPU;
			}
		}

		vidaCPU = vidaCPU - danoACPU;
		vidaJugador = vidaJugador - danoAJugador;

		String txtJ;
		if (jugadorFallo == true) {
			txtJ = accionJugador + " (SIN ENERGIA)";
		} else {
			txtJ = accionJugador + " (" + valJugador + ")";
		}

		String txtC;
		if (cpuFallo == true) {
			txtC = accionCPU + " (SIN ENERGIA)";
		} else {
			txtC = accionCPU + " (" + valCPU + ")";
		}

		vista.panelCombate.lblInfoCombate.setText("Tu: " + txtJ + " | CPU: " + txtC
				+ " -> Dano infligido: " + danoACPU + " | Recibido: " + danoAJugador);

		actualizarMarcadores();

		if (vidaJugador <= 0 || vidaCPU <= 0) {
			boolean ganaJugador;

			if (vidaJugador <= 0 && vidaCPU <= 0) {
				if (danoACPU > danoAJugador) {
					ganaJugador = true;
				} else if (danoAJugador > danoACPU) {
					ganaJugador = false;
				} else {
					if (vidaJugador >= vidaCPU) {
						ganaJugador = true;
					} else {
						ganaJugador = false;
					}
				}
			} else if (vidaCPU <= 0) {
				ganaJugador = true;
			} else {
				ganaJugador = false;
			}

			terminarCombate(ganaJugador);
		}
	}

	private void terminarCombate(boolean ganaJugador) {
		combateTerminado = true;
		habilitarBotonesCombate(false);

		if (vidaJugador <= 0) {
			vista.panelCombate.lblKOJugador.setVisible(true);
		}
		if (vidaCPU <= 0) {
			vista.panelCombate.lblKOCPU.setVisible(true);
		}

		vista.panelCombate.lblDesbloqueo.setText("");

		if (ganaJugador) {
			vista.panelCombate.lblTituloResultado.setText("VICTORIA DE " + jugador.getNombre() + "!");
			vista.panelCombate.lblTituloResultado.setForeground(new Color(90, 235, 130));

			vista.panelCombate.btnContinuar.setText("VOLVER AL MENU");
		} else {
			vista.panelCombate.lblTituloResultado.setText("DERROTA ANTE " + cpu.getNombre());
			vista.panelCombate.lblTituloResultado.setForeground(new Color(245, 85, 85));
			vista.panelCombate.btnContinuar.setText("VOLVER AL MENU");
		}

		String resumen = jugador.getNombre() + " VS " + cpu.getNombre() + "\n";

		vista.panelCombate.txtResumenCombate.setText(resumen);
		vista.panelCombate.panelResultado.setVisible(true);
	}

	private void procesarContinuar() {
		vista.panelCombate.panelResultado.setVisible(false);
		vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
	}

	private void actualizarMarcadores() {
		int vj = Math.max(0, vidaJugador);
		int vc = Math.max(0, vidaCPU);

		vista.panelCombate.lblVidaJugador.setText(String.valueOf(vj));
		vista.panelCombate.barraVidaJugador.setValue(vj);
		actualizarColorBarraVida(vista.panelCombate.barraVidaJugador, vj);

		vista.panelCombate.lblVidaCPU.setText(String.valueOf(vc));
		vista.panelCombate.barraVidaCPU.setValue(vc);
		actualizarColorBarraVida(vista.panelCombate.barraVidaCPU, vc);

		vista.panelCombate.lblCansancioJugador.setText(String.valueOf(cansancioJugador));
		vista.panelCombate.barraCansancioJugador.setValue(cansancioJugador);

		vista.panelCombate.lblCansancioCPU.setText(String.valueOf(cansancioCPU));
		vista.panelCombate.barraCansancioCPU.setValue(cansancioCPU);
	}

	private void actualizarColorBarraVida(JProgressBar barra, int vida) {
		if (vida > 50) {
			barra.setForeground(new Color(45, 195, 85));
		} else if (vida > 25) {
			barra.setForeground(new Color(245, 185, 0));
		} else {
			barra.setForeground(new Color(230, 50, 40));
		}
	}
}
