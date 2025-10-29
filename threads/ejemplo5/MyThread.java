package ejemplo5;

public class MyThread extends Thread {

    private String nameFile;
    private String extension;
    private int size;

    public MyThread(String nameFile, String extension, int size) {
        this.nameFile = nameFile;
        this.extension = extension;
        this.size = size;
    }

    @Override
    public void run() {
        dowloadFile();
    }

    public void dowloadFile() {
            System.out.println("Descargando " + this.nameFile + "." + this.extension +" (" + this.size + " MB)..."  );
            System.out.println("Descarga Completa: " + this.nameFile + "." + this.extension);
    }
}
