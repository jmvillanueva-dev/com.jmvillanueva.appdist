import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {

        // 1. Crear el socket del servidor
        int port = 5000;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("[ON] Waiting for connection...");

            while (true) {
                // 2. Esperar y aceptar las conexiones de los clientes
                Socket clientSocket = serverSocket.accept();

                // 3. Crear un hilo para manejar la conexión del cliente
                /*
                ClientThread thread = new ClientThread(clientSocket);
                thread.start();
                */
                ClientThreadFor threadFor = new ClientThreadFor(clientSocket);
                threadFor.start();
            }


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
