package ejemplo4;

public class MyThread extends Thread {

    // Objeto
    private static final Object lock = new Object();
    private int idHilo;

    public MyThread(int idHilo) {
        this.idHilo = idHilo;
    }

    @Override
    public void run() {
        printNum();
    }

    public synchronized void printNum() {
        synchronized (lock) {
            System.out.println("Hilo " + idHilo + " inicia impresión" );
            for (int i = 0; i < 5; i++) {
                System.out.println("Hilo " + idHilo + "# " + i);
            }
            System.out.println("Hilo " + idHilo + " fin impresion" );
        }
    }

}
