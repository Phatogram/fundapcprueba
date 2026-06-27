package dash.upc.pe;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.google.gson.Gson;

import static spark.Spark.*;

/**
 * Tablero  (PROYECTO BASE - INCOMPLETO)
 * -------------------------------------
 * Consume el servicio EstacionServer y muestra las lecturas para verificar que
 * se hayan formado correctamente. Usa SparkJava en el puerto 8080.
 *
 * Debe exponer:
 *   GET /panel      -> consume /lecturas de EstacionServer y muestra un resumen  <-- TODO P1
 *   GET /panelhtml  -> consume /reporte de EstacionServer y lo muestra en HTML    <-- TODO P1
 *
 * El metodo consumeWebService(...) ya esta implementado y se puede reutilizar.
 */
public class Tablero {

	// EstacionServer corre por defecto en el puerto 4567
	private static final String BASE = "http://127.0.0.1:4567";

	public static void main(String[] args) {
		System.out.println("Tablero:");
		System.out.println(getCurrentTimeStamp());
		port(8080);

		get("/panel", (req, res) -> {
			res.type("text/html");
			String url = BASE + "/lecturas";
			String cadena = consumeWebService(url);
			// TODO (Pregunta 1): convertir 'cadena' (JSON) a un objeto Lectura con Gson
			//   y devolver un resumen HTML con: estacion, ciudad, temperatura y estado.
			//   Pista: Gson gson = new Gson();
			//          Lectura l = gson.fromJson(cadena, Lectura.class);
			return "TODO: mostrar el resumen de la lectura consumida desde " + url;
		});

		get("/panelhtml", (req, res) -> {
			res.type("text/html");
			String url = BASE + "/reporte";
			// TODO (Pregunta 1): consumir 'url' y devolver el HTML recibido.
			return "TODO: mostrar el reporte HTML consumido desde " + url;
		});
	}

	/** Consume un servicio web por GET y devuelve la respuesta como texto. (COMPLETO) */
	private static String consumeWebService(String url) {
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpGet request = new HttpGet(url);
			CloseableHttpResponse response = httpClient.execute(request);
			String result = EntityUtils.toString(response.getEntity());
			response.close();
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			return "Error al consumir el servicio web:  " + url;
		}
	}

	public static java.sql.Timestamp getCurrentTimeStamp() {
		java.util.Date today = new java.util.Date();
		return new java.sql.Timestamp(today.getTime());
	}
}
