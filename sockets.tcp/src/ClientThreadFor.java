import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientThreadFor extends Thread {

    private Socket clientSocket;

    // Definir arreglos de preguntas y respuestas
    String[] questions = {
            "¿Cuál es el país más grande del mundo?",
            "¿En qué continente se encuentra Egipto?",
            "¿Quién pintó la Mona Lisa?",
            "¿Cuál es el río más largo del mundo?",
            "¿En qué año llegó el hombre a la Luna?",
            "¿Cuál es el océano más grande del planeta?",
            "¿Qué científico propuso la teoría de la relatividad?",
            "¿Cuál es el idioma más hablado del mundo?"
    };

    String[] answers = {
            "rusia",
            "africa",
            "leonardo da vinci",
            "amazonas",
            "1969",
            "pacifico",
            "albert einstein",
            "mandarin"
    };

    public ClientThreadFor(Socket clientSocket) {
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
                    output.println(answer + "[P" + (i+1)  + "] " +sendData);

                    // Recibir datos
                    String receiveData = input.readLine();
                    System.out.println("[Cliente] >> " + receiveData);
                    receiveData = receiveData.trim().toLowerCase();

                    if (receiveData.equals(answers[i])) {
                        answer =  "Correcto ";
                        counter += 1;
                    } else {
                        answer =  "Incorrecto ";
                    }
                }

                output.println(answer + "[Puntaje Total]:  " + counter +"/8");
                clientSocket.close();
                break;
            }
            System.out.println("Cliente Desconectado");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
