import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {

    public static void main(String[] args) {

        try {
            // Obtener registro
            Registry registry = LocateRegistry.getRegistry("171.31.115.114", 1099);

            // Instanciar la interfaz
            RemoteInterface remoteObject = (RemoteInterface) registry.lookup("RemoteClient");

            float resultFloat = remoteObject.sum(49, 20);
            String resultString = remoteObject.mesagge("Jhonny Villanueva M.");

            System.out.println(resultString);
            System.out.println(resultFloat);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
