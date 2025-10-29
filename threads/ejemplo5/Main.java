package ejemplo5;

public class Main {

    public static void main(String[] args) {
        MyThread pdfFile = new MyThread("archivo3", "pdf",3);
        pdfFile.start();
        MyThread zipFile = new MyThread("archivo1", "zip",5);
        zipFile.start();
        MyThread mp4File = new MyThread("archivo2", "excel",7);
        mp4File.start();
    }
}
