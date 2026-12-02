package Vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;

public class PanelAyuda extends JPanel {

	private static final long serialVersionUID = 1L;
	public JPanel panel;
	public JLabel lblTitulo;
	public JTabbedPane tabbedPane;
	public JScrollPane scrollModos;
	public JTextArea txtModos;
	public JScrollPane scrollCombate;
	public JTextArea txtCombate;
	public JScrollPane scrollEstrategia;
	public JTextArea txtEstrategia;
	public JButton btnVolver;

	public PanelAyuda() {
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(new Color(32, 36, 48));
		panel.setBounds(0, 0, 900, 620);
		panel.setLayout(null);
		add(panel);

		lblTitulo = new JLabel("INFORMACION Y AYUDA DEL JUEGO");
		lblTitulo.setForeground(new Color(255, 200, 0));
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblTitulo.setBounds(40, 20, 550, 35);
		panel.add(lblTitulo);

		tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setFont(new Font("Tahoma", Font.BOLD, 14));
		tabbedPane.setBounds(40, 75, 815, 435);
		panel.add(tabbedPane);

		scrollModos = new JScrollPane();
		txtModos = new JTextArea();
		txtModos.setEditable(false);
		txtModos.setLineWrap(true);
		txtModos.setWrapStyleWord(true);
		txtModos.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtModos.setText(
			"MODO HISTORIA:\n" +
			"- Comienzas con los 5 luchadores principales desbloqueados (Ryu, Ken, Guile, Chun-Li y Honda).\n" +
			"- Deberas vencer a 5 rivales aleatorios consecutivos y finalmente al Jefe Final: M.Bison.\n" +
			"- Al derrotar a cada rival lo desbloquearas para poder elegirlo en siguientes intentos dentro del Modo Historia.\n" +
			"- Si pierdes un combate, se reinicia la cuenta de combates ganados, aunque mantienes los personajes desbloqueados mientras no salgas al menu principal.\n" +
			"- Al derrotar a M.Bison veras el final de la historia de tu luchador.\n\n" +
			"MODO ENFRENTAMIENTO (1 VS 1):\n" +
			"- Permite elegir libremente entre los 15 luchadores tanto para el Jugador como para la CPU.\n" +
			"- Ideal para practicar estrategias o probar personajes bloqueados.\n\n" +
			"DIFICULTAD CPU:\n" +
			"- Desde el menu principal puedes seleccionar FACIL, NORMAL o DIFICIL para ajustar el comportamiento de la CPU."
		);
		scrollModos.setViewportView(txtModos);
		tabbedPane.addTab("Modos de Juego", scrollModos);

		scrollCombate = new JScrollPane();
		txtCombate = new JTextArea();
		txtCombate.setEditable(false);
		txtCombate.setLineWrap(true);
		txtCombate.setWrapStyleWord(true);
		txtCombate.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtCombate.setText(
			"SISTEMA DE COMBATE:\n" +
			"- Ambos luchadores comienzan cada combate con 100 puntos de Vida y 100 puntos de Cansancio (Energia).\n" +
			"- Cada combate tiene un temporizador de 60 segundos. Si se agota el tiempo, gana quien tenga mas vida.\n\n" +
			"LAS 3 ACCIONES:\n" +
			"1. ATACAR (Atributo Potencia):\n" +
			"   Genera un valor entero aleatorio entre el 50% y el 100% de la Potencia del luchador.\n" +
			"   Resta ese valor al cansancio propio y quita esa cantidad de vida al rival.\n\n" +
			"2. DEFENDER (Atributo Velocidad):\n" +
			"   Genera un valor entero aleatorio entre el 50% y el 100% de la Velocidad del luchador.\n" +
			"   Consume la mitad de ese valor (redondeando al alza) de cansancio.\n" +
			"   Si el rival ataca, bloquea el golpe: solo recibiras dano si su ataque supera tu defensa (la diferencia).\n\n" +
			"3. DESCANSAR (Atributo Fisico):\n" +
			"   Genera un valor entero aleatorio entre el 50% y el 100% del Fisico del luchador y lo suma a su cansancio (maximo 100).\n" +
			"   Cuidado: quedas indefenso si el rival decide atacar ese turno.\n\n" +
			"FALLO POR FALTA DE ENERGIA:\n" +
			"- Si intentas atacar o defender sin tener suficiente cansancio disponible, fallaras el movimiento y perderas el turno."
		);
		scrollCombate.setViewportView(txtCombate);
		tabbedPane.addTab("Reglas del Combate", scrollCombate);

		scrollEstrategia = new JScrollPane();
		txtEstrategia = new JTextArea();
		txtEstrategia.setEditable(false);
		txtEstrategia.setLineWrap(true);
		txtEstrategia.setWrapStyleWord(true);
		txtEstrategia.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtEstrategia.setText(
			"CONSEJOS Y ESTRATEGIAS:\n" +
			"- Controla siempre tu barra de cansancio: si baja de 30-35 con personajes muy potentes como Honda o Zangief, corres el riesgo de fallar el ataque.\n" +
			"- Si ves que la CPU tiene muy poca energia, es muy probable que descanse en el siguiente turno: aprovecha para atacar con todo.\n" +
			"- Los personajes rapidos como Cammy, Vega o Chun-Li bloquean casi cualquier ataque gastando muy poca energia.\n" +
			"- En caso de doble K.O. en el mismo turno, gana el luchador que haya golpeado mas fuerte en ese turno.\n" +
			"- Consulta la pantalla de Descripcion de Personajes para conocer los puntos fuertes de cada rival antes de combatir."
		);
		scrollEstrategia.setViewportView(txtEstrategia);
		tabbedPane.addTab("Estrategias", scrollEstrategia);

		btnVolver = new JButton("VOLVER");
		btnVolver.setBackground(new Color(200, 60, 60));
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnVolver.setFocusPainted(false);
		btnVolver.setBounds(40, 530, 150, 42);
		panel.add(btnVolver);
	}
}
