package ejemplo3;

public class MyThread extends Thread{
    
    @Override
    public void run() {
        counter("Hilo");
    }

    public synchronized static void counter(String m ) {
        for (int i = 0; i < 5; i++){
            System.out.println(m + " " + i);
        }
    }
}
