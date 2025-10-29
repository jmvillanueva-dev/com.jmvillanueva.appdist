import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {

    public static void main(String[] args) {
        int serverPort = 5000;

        // Crear socket UDP
        try {
            InetAddress serverIpAddress = InetAddress.getByName("localhost");

            DatagramSocket socket = new DatagramSocket(); // <- / El puerto en el cliente puede ser cualquiera
            // Mensaje de respuesta
            String response = "Hola, desde el cliente";
            // Arreglo de bytes para enviar
            byte[] bufferOut = response.getBytes();
            // Crear datagram para enviar el mensaje
            DatagramPacket datagramOut = new DatagramPacket(bufferOut, bufferOut.length, serverIpAddress, serverPort);
            socket.send(datagramOut);

            // RECIBIR
            byte[] bufferEnter = new byte[1024]; // <- Inidicar un valor max para el tamaño del datagrama
            // Crear datagrama para recibir datos
            DatagramPacket datagram = new DatagramPacket(bufferEnter, bufferEnter.length);

            // Esperando recibir el mensaje del cliente
            socket.receive(datagram);

            // Extraer informacion del datagrama recibido
            String message = new String(datagram.getData(), 0, datagram.getLength());
            System.out.println("Message from server: " + message);
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
