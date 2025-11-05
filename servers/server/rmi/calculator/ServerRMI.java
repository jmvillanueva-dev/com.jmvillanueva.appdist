package server.rmi.calculator;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerRMI {

    public static void main(String[] args) {

        try {
            // 1. Instanciar la implementacion de la interfaz
            CalculatorInterface remoteObject = new CalculatorInterfaceImpl();

            // 2. Crear registro RMI en un puerto especifico
            Registry registry = LocateRegistry.createRegistry(1099);

            // 3. Vincular la implementacion de la interfaz con un nombre especifico
            registry.rebind("RemoteClient", remoteObject);
            System.out.println(">> server.rmi.ejemplo1.Server ready!");
        } catch (RemoteException e) {
            e.printStackTrace();
        }

    }
}
