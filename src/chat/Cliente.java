package chat;
import java.io.IOException;
import java.net.Socket;

/**
 * Clase principal del Cliente para el chat asíncrono.
 * Inicia activamente la conexión TCP con el servidor para establecer la comunicación.
 */
public class Cliente {
    
	/**
     * Punto de entrada del cliente.
     * Se conecta al servidor indicado y lanza los hilos asíncronos para enviar y recibir mensajes.
     *
     */
    public static void main(String[] args) {
        // Localhost y puerto 
        final String HOST = "localhost";
        final int PUERTO = 5005;

        System.out.println("CHAT ASÍNCRONO: CLIENTE");
        System.out.println("Intentando conectar al servidor en " + HOST + ":" + PUERTO + "...");

        try {
            // Solicitamos conexión al servidor 
            Socket socketServidor = new Socket(HOST, PUERTO);
            System.out.println("Conexión establecida con el servidor");
            System.out.println("Escribe 'salir' para terminar");
            System.out.println("---------------------------------------------------------------");

  
            // Inicializamos los procesos de envío y recepción con el socket del servidor
            HiloEnvio envio = new HiloEnvio(socketServidor);
            HiloLector recepcion = new HiloLector(socketServidor);

            // Creamos los hilos y los iniciamos
            Thread hiloE = new Thread(envio);
            Thread hiloR = new Thread(recepcion);

            // Inicia ambos hilos
            hiloE.start(); 
            hiloR.start();

        } catch (IOException e) {
            System.err.println("No se pudo conectar al servidor.Error: " + e.getMessage());
        }
    }
}