package server.rmi.calculator;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalculatorInterface extends Remote {

    // Metodo para sumar dos números
    double suma(double a, double b) throws RemoteException;

    // Metodo para restar dos números
    double resta(double a, double b) throws RemoteException;

    // Metodo para multiplicar dos números
    double multiplicacion(double a, double b) throws RemoteException;

    // Metodo para dividir dos números
    double division(double a, double b) throws RemoteException;
}
