package chat;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Clase principal del Servidor para el chat asíncrono.
 * Espera la conexión de un cliente por TCP para iniciar la comunicación 
 */
public class Servidor {
	/**
     * Punto de entrada del servidor.
     * Abre el puerto, espera la conexión del cliente y lanza los hilos asíncronos.
     *
     */
    public static void main(String[] args) {
        // Puerto en el que el servidor estará a la escucha
        final int PUERTO = 5005; 
        
        System.out.println("CHAT ASÍNCRONO: SERVIDOR ");

        // Aseguramos que el ServerSocket se cierre automáticamente al finalizar
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor a la escucha en el puerto " + PUERTO + ". Esperando cliente...");
            
            // Bloqueamos la ejecución del Servidor hasta que un cliente se conecta.
            Socket socketCliente = serverSocket.accept();
            System.out.println("Cliente conectado desde " + socketCliente.getInetAddress().getHostAddress() );
            System.out.println("Escribe 'salir' para terminar)");
            System.out.println("---------------------------------------------------------------");


            // Creamos las instancias de nuestros procesos de envío y recepción 
            HiloEnvio envio = new HiloEnvio(socketCliente);
            HiloLector recepcion = new HiloLector(socketCliente);

            // Creamos los hilos 
            Thread hiloE = new Thread(envio);
            Thread hiloR = new Thread(recepcion);
            
            // Iniciamos ambos hilos para que funcionen de forma asíncrona
            hiloE.start();
            hiloR.start(); 

        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}