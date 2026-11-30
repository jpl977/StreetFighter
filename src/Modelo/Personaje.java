package Modelo;

public class Personaje {

	private String nombre;
	private String nacionalidad;
	private int edad;
	private String estatura;
	private String peso;
	private int potencia;
	private int velocidad;
	private int fisico;
	private String descripcion;
	private String finalHistoria;
	private String rutaImagen;
	private String rutaGif;
	private boolean desbloqueado;
	private int victorias;
	private int derrotas;
	private int danoTotal;

	public Personaje(String nombre, String nacionalidad, int edad, String estatura, String peso,
			int potencia, int velocidad, int fisico, String descripcion, String finalHistoria,
			String rutaImagen, String rutaGif, boolean desbloqueado) {
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.edad = edad;
		this.estatura = estatura;
		this.peso = peso;
		this.potencia = potencia;
		this.velocidad = velocidad;
		this.fisico = fisico;
		this.descripcion = descripcion;
		this.finalHistoria = finalHistoria;
		this.rutaImagen = rutaImagen;
		this.rutaGif = rutaGif;
		this.desbloqueado = desbloqueado;
		this.victorias = 0;
		this.derrotas = 0;
		this.danoTotal = 0;
	}

	public String getNombre() {
		return nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public int getEdad() {
		return edad;
	}

	public String getEstatura() {
		return estatura;
	}

	public String getPeso() {
		return peso;
	}

	public int getPotencia() {
		return potencia;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public int getFisico() {
		return fisico;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getFinalHistoria() {
		return finalHistoria;
	}

	public String getRutaImagen() {
		return rutaImagen;
	}

	public String getRutaGif() {
		return rutaGif;
	}

	public boolean isDesbloqueado() {
		return desbloqueado;
	}

	public void setDesbloqueado(boolean desbloqueado) {
		this.desbloqueado = desbloqueado;
	}

	public int getVictorias() {
		return victorias;
	}

	public void setVictorias(int victorias) {
		this.victorias = victorias;
	}

	public int getDerrotas() {
		return derrotas;
	}

	public void setDerrotas(int derrotas) {
		this.derrotas = derrotas;
	}

	public int getDanoTotal() {
		return danoTotal;
	}

	public void setDanoTotal(int danoTotal) {
		this.danoTotal = danoTotal;
	}
}
