package Controlador;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JProgressBar;
import Modelo.GestorDatos;
import Modelo.Personaje;
import Vista.Vista;

public class ControladorCombate implements ActionListener {

	private Vista vista;
	private ControladorSeleccion controladorSeleccion;
	private Random random;

	private Personaje jugador;
	private Personaje cpu;
	private int vidaJugador;
	private int cansancioJugador;
	private int vidaCPU;
	private int cansancioCPU;

	private boolean esModoHistoria;
	private ArrayList<Personaje> rivalesHistoria;
	private Personaje personajeADesbloquear;
	private int combatesGanadosHistoria;
	private boolean combateTerminado;
	private boolean jugadorGanoCombate;

	public ControladorCombate(Vista vista) {
		this.vista = vista;
		this.random = new Random();
		this.rivalesHistoria = new ArrayList<Personaje>();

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

	public void setControladorSeleccion(ControladorSeleccion controladorSeleccion) {
		this.controladorSeleccion = controladorSeleccion;
	}

	public void iniciarEnfrentamiento(Personaje jugador, Personaje cpu) {
		this.esModoHistoria = false;
		this.jugador = jugador;
		this.cpu = cpu;
		vista.panelCombate.lblRonda.setText("ENFRENTAMIENTO 1 VS 1");
		prepararCombate();
	}

	public void iniciarModoHistoria(Personaje jugador) {
		this.esModoHistoria = true;
		this.jugador = jugador;
		this.combatesGanadosHistoria = 0;
		this.personajeADesbloquear = null;

		// 1. Buscar los personajes que aun estan bloqueados (sin contar M.BISON)
		ArrayList<Personaje> bloqueados = new ArrayList<Personaje>();
		for (Personaje p : GestorDatos.personajes) {
			if (!p.isDesbloqueado() && !p.getNombre().equals("M.BISON")) {
				bloqueados.add(p);
			}
		}

		// Elegir aleatoriamente el 5o rival de entre los que NO estan desbloqueados
		if (!bloqueados.isEmpty()) {
			Collections.shuffle(bloqueados);
			this.personajeADesbloquear = bloqueados.get(0);
		}

		// 2. Elegir los 4 primeros rivales totalmente aleatorios (excluyendo jugador, M.BISON y el 5o)
		ArrayList<Personaje> candidatosPrimerosCuatro = new ArrayList<Personaje>();
		for (Personaje p : GestorDatos.personajes) {
			boolean esJugador = p.getNombre().equals(jugador.getNombre());
			boolean esJefe = p.getNombre().equals("M.BISON");
			boolean esQuinto = (personajeADesbloquear != null && p.getNombre().equals(personajeADesbloquear.getNombre()));

			if (!esJugador && !esJefe && !esQuinto) {
				candidatosPrimerosCuatro.add(p);
			}
		}
		Collections.shuffle(candidatosPrimerosCuatro);

		rivalesHistoria.clear();
		for (int i = 0; i < 4; i++) {
			rivalesHistoria.add(candidatosPrimerosCuatro.get(i));
		}

		// El 5o combate es contra el bloqueado (si ya estuvieran todos desbloqueados, uno aleatorio)
		if (personajeADesbloquear != null) {
			rivalesHistoria.add(personajeADesbloquear);
		} else {
			rivalesHistoria.add(candidatosPrimerosCuatro.get(4));
		}

		// El 6o combate siempre es contra el jefe final M.BISON
		rivalesHistoria.add(GestorDatos.buscarPorNombre("M.BISON"));

		lanzarSiguienteCombateHistoria();
	}

	private void lanzarSiguienteCombateHistoria() {
		this.cpu = rivalesHistoria.get(combatesGanadosHistoria);
		if (combatesGanadosHistoria == 5) {
			vista.panelCombate.lblRonda.setText("COMBATE 6 (FINAL) - JEFE: M.BISON!");
		} else if (combatesGanadosHistoria == 4) {
			vista.panelCombate.lblRonda.setText("MODO HISTORIA - COMBATE 5 DE 6 (ASPIRANTE A DESBLOQUEAR)");
		} else {
			vista.panelCombate.lblRonda.setText("MODO HISTORIA - COMBATE " + (combatesGanadosHistoria + 1) + " DE 6");
		}
		prepararCombate();
	}

	private void prepararCombate() {
		this.vidaJugador = 100;
		this.cansancioJugador = 100;
		this.vidaCPU = 100;
		this.cansancioCPU = 100;
		this.combateTerminado = false;
		this.jugadorGanoCombate = false;

		vista.panelCombate.panelResultado.setVisible(false);
		vista.panelCombate.lblKOJugador.setVisible(false);
		vista.panelCombate.lblKOCPU.setVisible(false);
		habilitarBotonesCombate(true);

		vista.panelCombate.lblNombreJugador.setText(jugador.getNombre());
		vista.panelCombate.lblNombreCPU.setText(cpu.getNombre());

		// Cargar directamente los GIFs animados (220x220) sin escalar para que mantengan la animacion
		vista.panelCombate.lblFotoJugador.setIcon(new ImageIcon(jugador.getRutaGif()));
		vista.panelCombate.lblFotoCPU.setIcon(new ImageIcon(cpu.getRutaGif()));

		vista.panelCombate.lblInfoCombate.setText("Combate iniciado: " + jugador.getNombre() + " vs " + cpu.getNombre());
		actualizarMarcadores();
	}

	private void habilitarBotonesCombate(boolean estado) {
		vista.panelCombate.btnAtacar.setEnabled(estado);
		vista.panelCombate.btnDefender.setEnabled(estado);
		vista.panelCombate.btnDescansar.setEnabled(estado);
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
		int min = (int) Math.ceil(atributo * 0.5);
		return min + random.nextInt(atributo - min + 1);
	}

	private String elegirAccionCPU() {
		int tirada = random.nextInt(3);
		if (tirada == 0) return "ATACAR";
		if (tirada == 1) return "DEFENDER";
		return "DESCANSAR";
	}

	private void ejecutarTurno(String accionJugador) {
		if (combateTerminado) {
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
				cansancioJugador -= valJugador;
			}
		} else if (accionJugador.equals("DEFENDER")) {
			valJugador = valorAleatorioAtributo(jugador.getVelocidad());
			int coste = (int) Math.ceil(valJugador / 2.0);
			if (coste > cansancioJugador) {
				jugadorFallo = true;
				valJugador = 0;
			} else {
				cansancioJugador -= coste;
			}
		} else {
			valJugador = valorAleatorioAtributo(jugador.getFisico());
			cansancioJugador += valJugador;
			if (cansancioJugador > 100) cansancioJugador = 100;
		}

		int valCPU = 0;
		boolean cpuFallo = false;
		if (accionCPU.equals("ATACAR")) {
			valCPU = valorAleatorioAtributo(cpu.getPotencia());
			if (valCPU > cansancioCPU) {
				cpuFallo = true;
				valCPU = 0;
			} else {
				cansancioCPU -= valCPU;
			}
		} else if (accionCPU.equals("DEFENDER")) {
			valCPU = valorAleatorioAtributo(cpu.getVelocidad());
			int coste = (int) Math.ceil(valCPU / 2.0);
			if (coste > cansancioCPU) {
				cpuFallo = true;
				valCPU = 0;
			} else {
				cansancioCPU -= coste;
			}
		} else {
			valCPU = valorAleatorioAtributo(cpu.getFisico());
			cansancioCPU += valCPU;
			if (cansancioCPU > 100) cansancioCPU = 100;
		}

		int danoACPU = 0;
		int danoAJugador = 0;

		if (accionJugador.equals("ATACAR") && !jugadorFallo) {
			if (accionCPU.equals("DEFENDER") && !cpuFallo) {
				if (valJugador > valCPU) {
					danoACPU = valJugador - valCPU;
				}
			} else {
				danoACPU = valJugador;
			}
		}

		if (accionCPU.equals("ATACAR") && !cpuFallo) {
			if (accionJugador.equals("DEFENDER") && !jugadorFallo) {
				if (valCPU > valJugador) {
					danoAJugador = valCPU - valJugador;
				}
			} else {
				danoAJugador = valCPU;
			}
		}

		vidaCPU -= danoACPU;
		vidaJugador -= danoAJugador;

		String txtJ = jugadorFallo ? accionJugador + " (SIN ENERGIA)" : accionJugador + " (" + valJugador + ")";
		String txtC = cpuFallo ? accionCPU + " (SIN ENERGIA)" : accionCPU + " (" + valCPU + ")";
		vista.panelCombate.lblInfoCombate.setText(
			"Tu: " + txtJ + " | CPU: " + txtC +
			" -> Dano infligido: " + danoACPU + " | Recibido: " + danoAJugador
		);

		actualizarMarcadores();

		if (vidaJugador <= 0 || vidaCPU <= 0) {
			boolean ganaJugador;
			if (vidaJugador <= 0 && vidaCPU <= 0) {
				if (danoACPU != danoAJugador) {
					ganaJugador = danoACPU > danoAJugador;
				} else {
					ganaJugador = vidaJugador >= vidaCPU;
				}
			} else {
				ganaJugador = vidaCPU <= 0;
			}
			terminarCombate(ganaJugador);
		}
	}

	private void terminarCombate(boolean ganaJugador) {
		combateTerminado = true;
		jugadorGanoCombate = ganaJugador;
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

			if (esModoHistoria) {
				if (combatesGanadosHistoria == 5) {
					// Solo se desbloquea el 5o rival al derrotar a M.BISON (6o combate)
					if (personajeADesbloquear != null && !personajeADesbloquear.isDesbloqueado()) {
						personajeADesbloquear.setDesbloqueado(true);
						vista.panelCombate.lblDesbloqueo.setText("NUEVO PERSONAJE DESBLOQUEADO: " + personajeADesbloquear.getNombre() + "!");
					}
					vista.panelCombate.lblTituloResultado.setText("CAMPEON DEL TORNEO!");
					vista.panelCombate.btnContinuar.setText("VOLVER AL MENU");
				} else {
					if (combatesGanadosHistoria == 4 && personajeADesbloquear != null) {
						vista.panelCombate.lblDesbloqueo.setText("Derrota ahora a M.BISON para desbloquear a " + personajeADesbloquear.getNombre() + "!");
					}
					vista.panelCombate.btnContinuar.setText("SIGUIENTE COMBATE");
				}
			} else {
				vista.panelCombate.btnContinuar.setText("VOLVER AL MENU");
			}
		} else {
			vista.panelCombate.lblTituloResultado.setText("DERROTA ANTE " + cpu.getNombre());
			vista.panelCombate.lblTituloResultado.setForeground(new Color(245, 85, 85));
			vista.panelCombate.btnContinuar.setText(esModoHistoria ? "REINTENTAR HISTORIA" : "VOLVER AL MENU");
		}

		String resumen = jugador.getNombre() + " VS " + cpu.getNombre() + "\n";

		if (esModoHistoria && ganaJugador && combatesGanadosHistoria == 5) {
			resumen += "\n--- FINAL DE LA HISTORIA DE " + jugador.getNombre() + " ---\n" + jugador.getFinalHistoria();
		} else if (esModoHistoria && !ganaJugador) {
			resumen += "\nHas caido en combate. No has conseguido vencer a M.BISON, por lo que no desbloqueas el nuevo luchador y el torneo se reinicia.";
		}

		vista.panelCombate.txtResumenCombate.setText(resumen);
		vista.panelCombate.panelResultado.setVisible(true);
	}

	private void procesarContinuar() {
		vista.panelCombate.panelResultado.setVisible(false);

		if (esModoHistoria) {
			if (jugadorGanoCombate) {
				if (combatesGanadosHistoria == 5) {
					vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
				} else {
					combatesGanadosHistoria++;
					lanzarSiguienteCombateHistoria();
				}
			} else {
				vista.cardLayout.show(vista.panelContenedor, "PANEL_SELECCION");
				if (controladorSeleccion != null) {
					controladorSeleccion.abrirSeleccion(true);
				}
			}
		} else {
			vista.cardLayout.show(vista.panelContenedor, "PANEL_MENU");
		}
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