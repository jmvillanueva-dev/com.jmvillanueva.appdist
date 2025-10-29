import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClientMessageApp {

    public static void main(String[] args) {
        int serverPort = 5000;
        Scanner input = new Scanner(System.in);

        // Crear socket UDP
        try {
           InetAddress serverIpAddress = InetAddress.getByName("172.31.115.170");
            // InetAddress serverIpAddress = InetAddress.getByName("localhost");
            DatagramSocket socket = new DatagramSocket(); // <- / El puerto en el cliente puede ser cualquiera

            // Mensaje de respuesta
            System.out.print(">> Escribe un mensaje: ");
            String response = input.nextLine();

            while (!response.toLowerCase().equals("end")) {

               // Arreglo de bytes para enviar
                byte[] bufferOut = response.getBytes();

                // Crear datagram para enviar el mensaje
                DatagramPacket datagramOut = new DatagramPacket(bufferOut, bufferOut.length, serverIpAddress, serverPort);
                socket.send(datagramOut);

                // -> Recibir la respuesta del servidor
                byte[] bufferEnter = new byte[1024]; // <- Inidicar un valor max para el tamaño del datagrama
                // Crear datagrama para recibir datos
                DatagramPacket datagram = new DatagramPacket(bufferEnter, bufferEnter.length);
                // Esperando recibir el mensaje del cliente
                socket.receive(datagram);

                // Extraer y mostrar el mensaje del datagrama recibido
                String message = new String(datagram.getData(), 0, datagram.getLength());
                System.out.println("Message from server: " + message);

                // Solicitar un nuevo msj
                System.out.print(">> Escribe un mensaje: ");
                response = input.nextLine();

            }
            socket.close();
            input.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
