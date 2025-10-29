import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientThread extends Thread {

    private DatagramSocket socket;
    private DatagramPacket datagram;

    // Constructor
    public ClientThread(DatagramSocket socket, DatagramPacket datagram) {
        this.socket = socket;
        this.datagram = datagram;
    }

    @Override
    public void run() {
        // Extraer informacion del datagrama recibido
        String message = new String(datagram.getData(), 0, datagram.getLength());
        System.out.println("Message from server: " + message);

        // Obtener la direccion ip del cliente
        InetAddress ipAddress = datagram.getAddress();
        int port = datagram.getPort();

        // Mensaje de respuesta
        String response = "Hola, desde el servidor";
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
