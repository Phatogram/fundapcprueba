package app.upc.pe;

import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

/**
 * Sender  (PROYECTO BASE - INCOMPLETO)
 * ------------------------------------
 * Publica un mensaje de texto a una cola de ActiveMQ (tcp://localhost:61616).
 * El alumno debe completar la creacion y el envio del mensaje.
 */
public class EnviarMQ {

	public static void main(String[] args) {
		enviarAMQ("EST-001|Lima|22.4 C|NORMAL");
	}

	public static void enviarAMQ(String mensaje) {
		try {
			ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
			Connection connection = factory.createConnection();
			connection.start();

			Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
			Destination destino = session.createQueue("Estaciones");
			MessageProducer productor = session.createProducer(destino);

			// TODO (Pregunta 1): crear un TextMessage con 'mensaje' y enviarlo con el productor.
			//   Pista: TextMessage tm = session.createTextMessage(mensaje);
			//          productor.send(tm);
// COMPLETADO (Pregunta 1):
			TextMessage tm = session.createTextMessage(mensaje);
			productor.send(tm);
			session.close();
			connection.close();
			System.out.println("Mensaje procesado.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
