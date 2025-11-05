package server.rmi.ejemplo1;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class RemoteInterfaceImpl extends UnicastRemoteObject implements RemoteInterface {

    // Constructor
    protected RemoteInterfaceImpl() throws RemoteException {
        super();
    }

    // Implementamos todos los metodos.
    public float sum(float a, float b) {
        return a+b;
    }

    public String mesagge(String name){
        return "Hello " + name;
    }
}
