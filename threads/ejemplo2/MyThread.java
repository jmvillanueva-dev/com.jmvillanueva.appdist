package ejemplo2;

public class MyThread extends Thread {

    @Override
    public void run() {
        message(5);
    }
    
    public void message(int v) {
        for (int i = 0; i < v; i++) {
            System.out.println("Hilo " + i);
        }
    }
}
