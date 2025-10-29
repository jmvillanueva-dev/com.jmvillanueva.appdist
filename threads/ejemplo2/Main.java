package ejemplo2;

public class Main {

    public static void message(int v) {
        for (int i = 0; i < v; i++) {
            System.out.println("Hilo Principal " + i);
        }
    }
    
    public static void main(String[] args) {
        
        MyThread thread1 = new MyThread();
        thread1.start();

        // Ejecutar el método message() de la class Main
        message(3);
    }
}
