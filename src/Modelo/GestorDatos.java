package Modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class GestorDatos {

	public static ArrayList<Personaje> personajes = new ArrayList<Personaje>();
	public static String dificultad = "NORMAL";

	public static void cargarPersonajes() {
		personajes.clear();

		personajes.add(new Personaje(
			"RYU", "JAPON", 26, "1,75 m", "85 kg", 30, 29, 31,
			"Luchador entrenado por Gouken famoso por su potente Hadoken, golpe ganador con el que derroto a Sagat en el primer torneo y lo hirio gravemente.",
			"Tras derrotar a M.Bison, Ryu rechaza el trofeo del torneo y parte de nuevo por el mundo en busca de rivales mas fuertes para perfeccionar su arte marcial.",
			"imagenes/ryu.png", "imagenes/gifs/ryu.gif", true
		));

		personajes.add(new Personaje(
			"KEN", "EEUU", 25, "1,75 m", "86 kg", 32, 31, 27,
			"Descendiente de una rica familia estadounidense, su padre pago para formarle en karate. Discipulo de Gouken igual que Ryu pretende ser el mejor luchador del mundo, por encima de Ryu.",
			"Con M.Bison derrotado, Ken demuestra al mundo su valia como campeon y regresa a casa junto a su familia, listo para su proximo duelo amistoso con Ryu.",
			"imagenes/ken.png", "imagenes/gifs/ken.gif", true
		));

		personajes.add(new Personaje(
			"GUILE", "EEUU", 42, "1,85 m", "100 kg", 34, 25, 31,
			"Ingresa al torneo para poner a M.Bison bajo custodia por ser el asesino de su mejor amigo Charlie, solo la victoria sobre el mismo le hara enfrentarse a el y poder derrotarlo.",
			"Guile consigue vencer a M.Bison y llevarlo ante la justicia. Con la memoria de Charlie honrada, regresa por fin en paz junto a su esposa e hija.",
			"imagenes/guile.png", "imagenes/gifs/guile.gif", true
		));

		personajes.add(new Personaje(
			"CHUN-LI", "CHINA", 19, "1,65 m", "58 kg", 20, 35, 35,
			"Artista marcial experta y oficial de la Interpol. Sin descanso, ella busca venganza por la muerte de su padre a manos del lider de la organizacion criminal Shadaloo, M.Bison.",
			"Chun-Li desmantela Shadaloo tras vencer a M.Bison. Con el caso cerrado y la justicia cumplida por su padre, visita su tumba para despedirse en paz.",
			"imagenes/chunli.png", "imagenes/gifs/chunli.gif", true
		));

		personajes.add(new Personaje(
			"HONDA", "JAPON", 40, "1,89 m", "170 kg", 40, 20, 30,
			"Luchador de sumo profesional de Japon que entra al torneo para demostrar que el sumo es el mejor estilo de lucha del mundo por lo que retara a todo el que pretenda enfrentarse a el.",
			"E. Honda triunfa en el torneo demostrando la grandeza del sumo ante el mundo entero y celebra la victoria con un gran banquete en su dojo de Japon.",
			"imagenes/honda.png", "imagenes/gifs/honda.gif", true
		));

		personajes.add(new Personaje(
			"DHALSIM", "INDIA", 58, "1,76 m", "65 kg", 27, 34, 29,
			"Pacifista pero entro a un torneo de lucha para recaudar dinero para su aldea empobrecida. Ha dedicado su vida a la meditacion lo que le permite expulsar fuego por la boca y estirar su cuerpo.",
			"Dhalsim utiliza el premio del torneo para llevar comida, agua y prosperidad a su aldea en la India, regresando a su vida de meditacion junto a su familia.",
			"imagenes/dhalsim.png", "imagenes/gifs/dhalsim.gif", false
		));

		personajes.add(new Personaje(
			"BLANKA", "BRASIL", 27, "1,84 m", "98 kg", 29, 34, 27,
			"Hombre brasileno cuyo cuerpo ha sido infectado con demasiada clorofila proveniente de las selvas donde vive. Es famoso por su movimiento especial electrico y sus movimientos rodantes.",
			"Tras vencer en el torneo mundial, Blanka se reencuentra con su madre, quien lo reconoce por la tobillera que llevaba desde pequeno.",
			"imagenes/blanka.png", "imagenes/gifs/blanka.gif", false
		));

		personajes.add(new Personaje(
			"VEGA", "ESPANA", 24, "1,86 m", "80 kg", 27, 39, 24,
			"Luchador espanol contratado por Shadaloo que utiliza un estilo de lucha muy particular en el que mezcla una rapida habilidad de esquiva parecida a la esgrima con una potente garra.",
			"Vega demuestra su superioridad estetica y velocidad derrotando incluso a su antiguo jefe, reafirmando que la belleza y el poder le pertenecen.",
			"imagenes/vega.png", "imagenes/gifs/vega.gif", false
		));

		personajes.add(new Personaje(
			"ZANGIEF", "RUSIA", 44, "2,13 m", "160 kg", 38, 22, 30,
			"Luchador ruso acostumbrado a entrenar con grandes osos. Es un luchador lento, pero si logra agarrarte, estas acabado. Ingresa al evento por motivos economicos.",
			"El Ciclon Rojo se alza con la victoria ante el mundo entero y regresa a Rusia como un heroe nacional, celebrandolo bailando junto a sus seguidores.",
			"imagenes/zangief.png", "imagenes/gifs/zangief.gif", false
		));

		personajes.add(new Personaje(
			"DEE JAY", "JAMAICA", 31, "1,89 m", "87 kg", 28, 28, 34,
			"Cantante que se intereso en un torneo de lucha como medio para ganar popularidad. Su fortaleza viene de un desastre en un concierto que le hizo ganar una onda expansiva en sus punos.",
			"La victoria en el torneo dispara la fama de Dee Jay, quien lanza su nuevo disco numero uno en ventas inspirado en el ritmo de sus combates.",
			"imagenes/deejay.png", "imagenes/gifs/deejay.gif", false
		));

		personajes.add(new Personaje(
			"T.HAWK", "MEXICO", 39, "2,06 m", "112 kg", 36, 24, 30,
			"Ingresa al torneo para vengar a sus compatriotas indios nativos, ya que M.Bison destruyo su asentamiento por el oro y la cantidad de riquezas que poseian.",
			"Con la caida de M.Bison, T.Hawk recupera las tierras sagradas de su pueblo y comienza la reconstruccion de su hogar en Mexico.",
			"imagenes/thawk.png", "imagenes/gifs/thawk.gif", false
		));

		personajes.add(new Personaje(
			"CAMMY", "REINO UNIDO", 26, "1,68 m", "65 kg", 23, 40, 27,
			"Tiene algunos lazos misteriosos con M.Bison, es una especialista de las fuerzas especiales del ejercito britanico conocido como Delta Red.",
			"Cammy vence a M.Bison, descubre la verdad sobre su pasado y decide seguir adelante protegiendo al mundo junto a sus companeros de Delta Red.",
			"imagenes/cammy.png", "imagenes/gifs/cammy.gif", false
		));

		personajes.add(new Personaje(
			"BALROG", "EEUU", 35, "1,98 m", "118 kg", 39, 24, 27,
			"Ex boxeador profesional que trabaja bajo las ordenes de M.Bison en la organizacion criminal de Shadaloo. Lucha pura y exclusivamente con los punos.",
			"Balrog derroca a M.Bison y se queda con la fortuna del torneo, celebrando su victoria rodeado de lujos en Las Vegas.",
			"imagenes/balrog.png", "imagenes/gifs/balrog.gif", false
		));

		personajes.add(new Personaje(
			"SAGAT", "TAILANDIA", 49, "2,25 m", "150 kg", 37, 31, 22,
			"Integrante de Shadaloo, ingresa al torneo por venganza contra Ryu que anos antes en una pelea le causo la cicatriz que tiene en el pecho.",
			"Sagat recupera su honor como el emperador del Muay Thai tras conquistar el torneo y abandona Shadaloo para entrenar de nuevo en Tailandia.",
			"imagenes/sagat.png", "imagenes/gifs/sagat.gif", false
		));

		personajes.add(new Personaje(
			"M.BISON", "DESCONOCIDA", 51, "2,10 m", "115 kg", 34, 32, 34,
			"Lider de la organizacion criminal de Shadaloo. Es el organizador principal del torneo, aunque realmente es una tapadera, es un contrabandista de armas y drogas cegado por el poder.",
			"M.Bison aplasta a todos los aspirantes del torneo y consolida el dominio absoluto de Shadaloo sobre el mundo entero.",
			"imagenes/mbison.png", "imagenes/gifs/mbison.gif", false
		));

		cargarEstadisticas();
	}

	public static void resetearDesbloqueosHistoria() {
		for (int i = 0; i < personajes.size(); i++) {
			if (i < 5) {
				personajes.get(i).setDesbloqueado(true);
			} else {
				personajes.get(i).setDesbloqueado(false);
			}
		}
	}

	public static Personaje buscarPorNombre(String nombre) {
		for (Personaje p : personajes) {
			if (p.getNombre().equalsIgnoreCase(nombre)) {
				return p;
			}
		}
		return null;
	}

	public static void guardarEstadisticas() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("estadisticas.csv"));
			for (Personaje p : personajes) {
				bw.write(p.getNombre() + ";" + p.getVictorias() + ";" + p.getDerrotas() + ";" + p.getDanoTotal());
				bw.newLine();
			}
			bw.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void cargarEstadisticas() {
		File archivo = new File("estadisticas.csv");
		if (!archivo.exists()) {
			return;
		}
		try {
			BufferedReader br = new BufferedReader(new FileReader(archivo));
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] partes = linea.split(";");
				if (partes.length == 4) {
					Personaje p = buscarPorNombre(partes[0]);
					if (p != null) {
						p.setVictorias(Integer.parseInt(partes[1]));
						p.setDerrotas(Integer.parseInt(partes[2]));
						p.setDanoTotal(Integer.parseInt(partes[3]));
					}
				}
			}
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
