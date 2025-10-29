package ejemplo6;

public class MyThread extends Thread {

    private static final Object lock = new Object();
    private int idTurn;

    public MyThread(int idTurn) {
        this.idTurn = idTurn + 1;
    }

    @Override
    public void run() {
        printTurn();
    }

    public synchronized void printTurn() {
        synchronized (lock) {
            System.out.println("Turno " + idTurn + " asignado" );
        }
        System.out.println("Cliente " + idTurn + ":"+ " Recibí el turno " + idTurn );
    }
}
