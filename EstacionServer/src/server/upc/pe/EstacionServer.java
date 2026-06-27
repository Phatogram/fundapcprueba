package server.upc.pe;

import static spark.Spark.*;

import java.text.SimpleDateFormat;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import com.github.javafaker.Faker;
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
	private static final int TOTAL = 100;
	public static void main(String[] args) {

		System.out.println("EstacionServer:");
		System.out.println(getCurrentTimeStamp());
		List<Lectura> lecturas = generaData(TOTAL);
		System.out.println("Se generaron " + lecturas.size() + " lecturas distintas con Faker.");
		get("/hola", (req, res)-> "Estacion meteorologica- " + TOTAL + " lecturas generadas");
		get("/lecturas", (req, res) -> {
			res.type("application/json");
			Gson gson = new Gson();
			return gson.toJson(lecturas);
			// TODO (Pregunta 1): serializar 'lectura' a JSON con Gson y devolverlo.
			//   Pista: Gson gson = new Gson(); return gson.toJson(lectura);
		});

		get("/reporte", (req, res) -> {
			res.type("text/html");
			StringBuilder sb = new StringBuilder();
			for (Lectura l : lecturas) {
				sb.append(l.htmlString).append("<hr>");
			}
			return sb.toString();
			// TODO (Pregunta 1): devolver el HTML del reporte (lectura.htmlString).

		});
	}


	private static List<Lectura> generaData(int cantidad) {
		Faker faker = new Faker(new Locale("es"));
		List<Lectura> lista = new ArrayList<>();
		Set<String> estaciones = new HashSet<>();
		Set<String> ciudades = new HashSet<>();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		while (lista.size() < cantidad) {
// Estacion unica garantizada
			String estacion = "EST-" + String.format("%04d",faker.number().numberBetween(1, 9999));
			if (!estaciones.add(estacion)) continue;
// Ciudad distinta; si Faker repite, se desambigua con una sede
			String base = faker.address().cityName();
			String ciudad = base;
			int sede = 1;
			while (!ciudades.add(ciudad)) {
				ciudad = base + " (Sede " + (++sede) + ")";
			}
			double temp = faker.number().randomDouble(1,-5, 38);
			int hum = faker.number().numberBetween(20, 99);
			int pre = faker.number().numberBetween(990, 1030);
			Lectura l = new Lectura();
			l.estacion = estacion;
			l.ciudad = ciudad;
			l.temperatura = temp + " \u00b0C";
			l.humedad = hum + " %";
			l.presion = pre + " hPa";
			l.estado = (temp > 32 || hum > 90) ? "ALERTA" : "NORMAL";
			l.fechahora = sdf.format(getCurrentTimeStamp());
			l.subject = "Reporte de estacion " + estacion;
			l.procesaDatos();
			lista.add(l);
		}
		return lista;
	}
	/**
	 * Genera los datos de una lectura.
	 * INCOMPLETO: faltan campos y la llamada que arma el HTML.
	 */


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
