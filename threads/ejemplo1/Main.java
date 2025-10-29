package ejemplo1;

// Estudiante Jhonny Villanueva M.
public class Main {

    public static void main(String[] args) {
        for ( int i = 0; i < 5; i++) {
            System.out.println("Hilo Principal: P" + i);
        }

        // Instanciar hilos
        FirstThread myFirstThread = new FirstThread();
        SecondThread mySndThread = new SecondThread();

        // Llamar al método start() para ejecutar un hilo
        myFirstThread.start();
        mySndThread.start();
    }

}
