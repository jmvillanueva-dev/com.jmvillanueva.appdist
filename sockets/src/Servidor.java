import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {

    public static void main(String[] args) {
        int port = 5000;

        // Crear socket UDP
        try {
             DatagramSocket socket = new DatagramSocket(port);
             System.out.println("[ON] Servidor UDP iniciado en el puerto " + port);

            while(true){
                 // Arreglo de bytes para recibir los datos
                 byte[] bufferEnter = new byte[1024]; // <- Inidicar un valor max para el tamaño del datagrama
                 // Crear datagrama para recibir datos
                 DatagramPacket datagram = new DatagramPacket(bufferEnter, bufferEnter.length);

                 // Esperando recibir el mensaje del cliente
                 socket.receive(datagram);
                 ClientThread thread = new ClientThread(socket, datagram);
                 thread.start();
             }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
