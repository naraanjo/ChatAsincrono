package chat;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;
/**
 * Hilo encargado de leer mensajes del teclado y enviarlos al otro extremo.
 * Utiliza DataOutputStream para el envío de texto en formato UTF.
 */
public class HiloEnvio implements Runnable {

	private Socket socket;

	/**
	 * Constructor del hilo de envío.
	 *
	 * @param socket Socket de conexión ya establecido por el que se enviarán los mensajes.
	 */
	public HiloEnvio(Socket socket) {
		this.socket = socket;
	}

	/**
	 * Tarea principal del hilo.
	 * Lee constantemente de la entrada estándar y envía la información por el socket.
	 * Termina si el usuario escribe la palabra "salir".
	 */
	@Override
	public void run() {
		// Usamos DataOutputStream para poder enviar con writeUTF
		try (DataOutputStream enviarDatos = new DataOutputStream(socket.getOutputStream());
				Scanner teclado = new Scanner(System.in)) {

			String mensaje;

			while (true) {
				mensaje = teclado.nextLine();
				enviarDatos.writeUTF(mensaje); // Enviamos el mensaje en formato UTF

				if (mensaje.equalsIgnoreCase("salir")) {
					System.out.println("Has cerrado la conexión.");
					break;
				}
			}
		} catch (IOException e) {
			System.err.println("Error en el hilo de envío: " + e.getMessage());
		} finally {
			// Cerramos el socket al finalizar
			try {
				if (socket != null && !socket.isClosed())
					socket.close();
			} catch (IOException e) {
			}
		}
	}
}