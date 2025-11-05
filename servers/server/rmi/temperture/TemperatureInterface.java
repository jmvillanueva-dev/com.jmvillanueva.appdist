package server.rmi.temperture;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface TemperatureInterface extends Remote {

    // Convierte grados Celsius a Fahrenheit
    double celsiusToFahrenheit(double celsius) throws RemoteException;

    // Convierte grados Fahrenheit a Celsius
    double fahrenheitToCelsius(double fahrenheit) throws RemoteException;
}
