package server.upc.pe;

import static spark.Spark.*;

import java.text.SimpleDateFormat;

import com.google.gson.Gson;

import model.upc.pe.*;

/**
 * EstacionServer  (PROYECTO BASE - INCOMPLETO)
 * --------------------------------------------
 * Servicio que publica las lecturas de las estaciones meteorologicas a partir
 * de la plantilla PlantillaReporte.html. Usa SparkJava (puerto por defecto 4567).
 *
 * Debe exponer:
 *   GET /hola      -> prueba de vida (ya implementado)
 *   GET /lecturas  -> la(s) lectura(s) en formato JSON   <-- TODO Pregunta 1
 *   GET /reporte   -> la(s) lectura(s) en formato HTML    <-- TODO Pregunta 1
 *
 * El alumno debe COMPLETAR las partes marcadas con // TODO.
 */
public class EstacionServer {

	public static void main(String[] args) {
		System.out.println("EstacionServer:");
		System.out.println(getCurrentTimeStamp());

		get("/hola", (req, res) -> "Estacion meteorologica - servicio activo");

		get("/lecturas", (req, res) -> {
			res.type("application/json");
			Lectura lectura = generaData();
			// TODO (Pregunta 1): serializar 'lectura' a JSON con Gson y devolverlo.
			//   Pista: Gson gson = new Gson(); return gson.toJson(lectura);
			return "TODO: devolver la lectura como JSON";
		});

		get("/reporte", (req, res) -> {
			res.type("text/html");
			Lectura lectura = generaData();
			// TODO (Pregunta 1): devolver el HTML del reporte (lectura.htmlString).
			return "TODO: devolver el reporte en HTML";
		});
	}

	/**
	 * Genera los datos de una lectura.
	 * INCOMPLETO: faltan campos y la llamada que arma el HTML.
	 */
	private static Lectura generaData() {
		Lectura lectura = new Lectura();
		lectura.estacion = "EST-001";
		lectura.ciudad = "Lima";
		lectura.temperatura = "22.4 \u00b0C";
		// TODO (Pregunta 1): asignar los campos faltantes:
		//   humedad (ej. "68 %"), presion (ej. "1013 hPa"),
		//   estado (ej. "NORMAL"), subject (ej. "Reporte de estacion")
		//   y fechahora usando el formato dd/MM/yyyy HH:mm:ss.
		// TODO (Pregunta 1): invocar lectura.procesaDatos() para construir el HTML.
		return lectura;
	}

	public static java.sql.Timestamp getCurrentTimeStamp() {
		java.util.Date today = new java.util.Date();
		return new java.sql.Timestamp(today.getTime());
	}

	// Utilidad disponible para formatear la fecha si la necesita:
	@SuppressWarnings("unused")
	private static String ahora() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		return sdf.format(getCurrentTimeStamp());
	}
}
