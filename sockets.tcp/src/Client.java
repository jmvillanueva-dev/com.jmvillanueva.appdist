import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {
            // Crear el socket para conectarse al servidor
            Socket clientSocket = new Socket("localhost", 5000);

            // Crear buffers para enviar y recibir datos
            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                // Recibir datos
                String receiveData = input.readLine();
                System.out.println("[Server] >> " + receiveData);

                if (receiveData.contains("Puntaje")) {
                    clientSocket.close();
                    break;
                }

                // Enviar datos
                System.out.print("Ingrese un mensaje: ");
                String sendData = scanner.nextLine();
                output.println(sendData);
            }
            System.out.println("Cliente Desconectado");
            scanner.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
