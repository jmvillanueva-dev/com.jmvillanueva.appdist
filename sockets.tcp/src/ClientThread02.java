import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientThread02 extends Thread {

    private Socket clientSocket;

    // Definir arreglos de preguntas y respuestas
    String [] questions = {"Cuál es la capital de Ecuador?", "Cuánto es 2 + 2?", "Cuánto es 6-5?"};
    String [] answers = {"quito","4","1"};

    public ClientThread02(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try {
            // Crear buffers para enviar y recibir datos
            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true);
            String answer = "";
            int counter = 0;

            while (true) {

                for (int i = 0; i < questions.length; i++) {
                    // Enviar datos
                    String sendData = questions[i];
                    output.println(answer + sendData);

                    // Recibir datos
                    String receiveData = input.readLine();
                    System.out.println("[Cliente] >> " + receiveData);

                    if (receiveData.equals(answers[i])) {
                        answer =  "Correcto ";
                        counter += 1;
                    } else {
                        answer =  "Incorrecto ";
                    }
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
