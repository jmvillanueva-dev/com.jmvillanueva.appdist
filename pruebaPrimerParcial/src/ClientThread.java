import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientThread extends Thread {

    private DatagramSocket socket;
    private DatagramPacket datagram;
    private static final Object lock = new Object();

    // Constructor
    public ClientThread(DatagramSocket socket, DatagramPacket datagram) {
        this.socket = socket;
        this.datagram = datagram;
    }

    @Override
    public void run() {
        double score = 0;
        int idQuestion = 1;
        boolean endGame = true;

        while (idQuestion < 5 && endGame) {
            // Extraer informacion del datagrama recibido
            String message = new String(datagram.getData(), 0, datagram.getLength());
            message = message.toLowerCase();
            message = message.replaceAll(" ", "");

            // Obtener la direccion ip del cliente
            InetAddress ipAddress = datagram.getAddress();
            int port = datagram.getPort();

            // Mensaje de respuesta
            String response = "";

            switch (idQuestion) {
                case 1:
                    System.out.println(" >> [Cliente] Mensaje: " + message);
                    response = "> [Servidor] Bienvenido al Juego - Trivia del día:  [1] ¿Cuál es la capital del Ecuador?";
                    idQuestion = 2;
                    break;
                case 2:
                    System.out.println(" >> [Cliente] Mensaje: " + message);
                    System.out.println("Pregunta " + idQuestion);
                    if (message.equals("quito")) {
                        response = "> [OK] Correcto [2] ¿Cuántos planetas tiene el sistema solar?";
                        score += 33.33;
                        idQuestion++;
                    } else {
                        response = "[OK] Incorrecto [2] ¿Cuántos planetas tiene el sistema solar?";
                        idQuestion++;
                    }
                    break;
                case 3:
                    System.out.println(" >> [Cliente] Mensaje: " + message);
                    System.out.println("Pregunta " + idQuestion);
                    if (message.equals("nueve") || message.equals("9")) {
                        response = "> [OK] Correcto [3] ¿Cuánto es 2+2?";
                        score += 33.33;
                    } else {
                        response = "[OK] Incorrecto [3] ¿Cuánto es 2+2?";
                        idQuestion++;
                    }
                    break;
                case 4:
                    System.out.println(" >> [Cliente] Mensaje: " + message);
                    System.out.println("Pregunta " + idQuestion);
                    if (message.equals("cuatro") || message.equals("4")) {
                        score += 33.34;
                        response = "> [OK] Correcto [Resultado] Tus puntos son: " + score + "Cliente desconectado";
                        idQuestion++;
                        endGame = false;
                    } else {
                        response = "[OK] Incorrecto [Resultado] Tus puntos son: " + score + "\n Cliente desconectado";
                        idQuestion++;
                        endGame = false;
                    }
                    socket.close();
                    break;
                default:
                    break;
            }

            // Arreglo de bytes para enviar
            byte[] bufferOut = response.getBytes();
            // Crear datagram para enviar el mensaje
            DatagramPacket datagramOut = new DatagramPacket(bufferOut, bufferOut.length, ipAddress, port);
            try {
                socket.send(datagramOut);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }


    }
}
