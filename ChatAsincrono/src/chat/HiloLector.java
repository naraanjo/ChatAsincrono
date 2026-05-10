package chat;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;

/**
 * Hilo encargado de escuchar y mostrar los mensajes recibidos del otro extremo.
 * Utiliza DataInputStream para la lectura de texto en formato UTF.
 */
public class HiloLector implements Runnable {
    
    private Socket socket;

    /**
     * Constructor del hilo de recepción.
     * @param socket Socket de conexión ya establecido por el que se recibirán los mensajes.
     */
    public HiloLector(Socket socket) {
        this.socket = socket;
    }

    /**
     * Tarea principal del hilo.
     * Espera constantemente la llegada de datos por el socket y los imprime por pantalla.
     * Termina si el otro usuario envía "salir" o si se cierra la conexión.
     */
    @Override
    public void run() {
        // Usamos DataInputStream para poder leer con readUTF
        try (DataInputStream recibirDatos = new DataInputStream(socket.getInputStream())) {
            
            // Bucle infinito para seguir leyendo mensajes hasta que se reciba "salir" o se cierre la conexión
            while (true) {
                String mensajeRecibido = recibirDatos.readUTF();
                
                if (mensajeRecibido.equalsIgnoreCase("salir")) {
                    System.out.println("El otro usuario se ha desconectado.");
                    break;
                }
                
                System.out.println("Mensaje recibido: " + mensajeRecibido);
            }
        } catch (EOFException e) {
          
            System.out.println("Conexión finalizada.");
        } catch (IOException e) {
            System.out.println("Error o desconexión");
        } finally {
        	// Cerramos el socket al finalizar
            try {
                if (socket != null && !socket.isClosed()) socket.close();
                System.exit(0); 
            } catch (IOException e) {}
        }
    }
}