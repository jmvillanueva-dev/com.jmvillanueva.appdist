package server.rmi.ejemplo1;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteInterface extends Remote{

    // Metodos que el cliente puede invocar de forma remota
    float sum(float a, float b) throws RemoteException;
    String mesagge(String name) throws RemoteException;
}
