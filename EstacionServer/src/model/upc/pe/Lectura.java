package model.upc.pe;

/**
 * Modelo de una lectura de una estacion meteorologica.
 *
 * NOTA (alumno): el metodo procesaDatos() arma el HTML del reporte
 * reemplazando los campos de la plantilla PlantillaReporte.html.
 */
public class Lectura {
	public String estacion;
	public String ciudad;
	public String temperatura;
	public String humedad;
	public String presion;
	public String fechahora;
	public String estado; // NORMAL / ALERTA
	public String subject;
	public String htmlString;
	public void procesaDatos() {
		Lector lector = new Lector();
		String cadena = lector.plantilla("PlantillaReporte.html");
		cadena = cadena.replace("$estacion", this.estacion);
		cadena = cadena.replace("$ciudad", this.ciudad);
		cadena = cadena.replace("$temperatura", this.temperatura);
		cadena = cadena.replace("$humedad", this.humedad);
		cadena = cadena.replace("$presion", this.presion); // COMPLETADO (Pregunta 1)
		cadena = cadena.replace("$fechahora", this.fechahora); // COMPLETADO (Pregunta 1)
		this.htmlString = cadena;
	}
}
