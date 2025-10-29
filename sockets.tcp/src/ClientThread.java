import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientThread extends Thread {

    private Socket clientSocket;

    public ClientThread(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try {
            // Crear buffers para enviar y recibir datos
            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true);
            String answer;
            int counter = 0;

            while (true) {
                // Enviar datos
                String sendData = "[P1] ¿Cuanto es 2 + 2?";
                output.println(sendData);

                // Recibir datos
                String receiveData = input.readLine();
                System.out.println("[Cliente] >> " + receiveData);

                if (receiveData.equals("4")) {
                    answer =  "Correcto";
                    counter += 1;
                } else {
                    answer =  "Incorrecto";
                }
                output.println(answer + " [P2] ¿Cuánto es 4 x 3 ?");

                // Recibir datos
                receiveData = input.readLine();
                System.out.println("[Cliente] >> " + receiveData);

                if (receiveData.equals("12")) {
                    answer =  "Correcto";
                    counter += 1;
                } else {
                    answer =  "Incorrecto";
                }
                output.println(answer + " [P3] ¿Cuánto es 4 - 3 ?");

                // Recibir datos
                receiveData = input.readLine();
                System.out.println("[Cliente] >> " + receiveData);


                if (receiveData.equals("1")) {
                    answer =  "Correcto";
                    counter += 1;
                } else {
                    answer =  "Incorrecto";
                }
                output.println("[Puntaje Total]:  " + counter +"/3");
                clientSocket.close();
                break;
            }
            System.out.println("Cliente Desconectado");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
