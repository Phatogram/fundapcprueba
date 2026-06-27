package dash.upc.pe;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import java.lang.reflect.Type;
import java.util.List;
import com.google.gson.reflect.TypeToken;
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
	// Host de EstacionServer. Por defecto 127.0.0.1 (ejecucion local).
// En Docker se inyecta con la variable SERVIDOR_HOST (p.ej. "estacionserver").
	private static final String HOST =
			System.getenv().getOrDefault("SERVIDOR_HOST", "127.0.0.1");
	private static final String BASE = "http://" + HOST + ":4567";
	public static void main(String[] args) {
		System.out.println("Tablero:");
		System.out.println(getCurrentTimeStamp());
		System.out.println("Consumiendo EstacionServer en: " + BASE);
		port(8080);
		Gson gson = new Gson();
		Type tipoLista = new TypeToken<List<Lectura>>() {}.getType();
		get("/panel", (req, res)-> {
			res.type("text/html");
			String url = BASE + "/lecturas";
			String cadena = consumeWebService(url);
			List<Lectura> lecturas = gson.fromJson(cadena, tipoLista);
			StringBuilder sb = new StringBuilder();
			sb.append("<h3>Total de lecturas recibidas:")
					.append(lecturas.size())
					.append("</h3>");
			int i = 1;
			for (Lectura l : lecturas) {
				sb.append("<hr>")
						.append("#").append(i++).append(" ")
						.append("Estacion: ").append(l.estacion).append("<br>")
						.append("Ciudad: ").append(l.ciudad).append("<br>")
						.append("Temperatura: ").append(l.temperatura).append("<br>")
						.append("Estado: ").append(l.estado).append("<hr>");
			}
			return sb.toString();
		});
		get("/panelhtml", (req, res)-> {
			res.type("text/html");
			String url = BASE + "/reporte";
			return consumeWebService(url);
		});
	}
	private static String consumeWebService(String url) {
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpGet request = new HttpGet(url);
			CloseableHttpResponse response = httpClient.execute(request);
			String result = EntityUtils.toString(response.getEntity());
			response.close();
			return result;
		} catch (Exception e) {
			e.printStackTrace();
			return "Error al consumir el servicio web: " + url;
		}
	}

	public static java.sql.Timestamp getCurrentTimeStamp() {
		java.util.Date today = new java.util.Date();
		return new java.sql.Timestamp(today.getTime());
	}
}
