package model.upc.pe;

import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Lee un archivo de texto (la plantilla) y lo devuelve como String.
 * Esta clase ya esta completa: no requiere modificaciones.
 */
public class Lector {

	public String plantilla(String cadena) {
		String data = "";
		try {
			BufferedReader br = new BufferedReader(new FileReader(cadena));
			StringBuilder sb = new StringBuilder();
			String line = br.readLine();
			while (line != null) {
				sb.append(line);
				sb.append("\n");
				line = br.readLine();
			}
			data = sb.toString();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}
}
