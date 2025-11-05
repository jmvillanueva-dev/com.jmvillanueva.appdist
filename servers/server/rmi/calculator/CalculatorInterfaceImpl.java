package server.rmi.calculator;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorInterfaceImpl extends UnicastRemoteObject implements CalculatorInterface {

    // Constructor obligatorio que lanza RemoteException
    public CalculatorInterfaceImpl() throws RemoteException {
        super();
    }

    @Override
    public double suma(double a, double b) throws RemoteException {
        return a + b;
    }

    @Override
    public double resta(double a, double b) throws RemoteException {
        return a - b;
    }

    @Override
    public double multiplicacion(double a, double b) throws RemoteException {
        return a * b;
    }

    @Override
    public double division(double a, double b) throws RemoteException {
        if (b == 0) {
            throw new RemoteException("[Error]: División por cero no permitida.");
        }
        return a / b;
    }
}
