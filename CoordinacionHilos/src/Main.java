

public class Main {

    // public static volatile boolean hilo1Terminado;
    // public static  volatile boolean hilo2Terminado;

    public static void main(String[] args) {

        Hilo1 hilo1 = new Hilo1();
        Hilo2 hilo2 = new Hilo2();

        hilo1.start();
        hilo2.start();

        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Ambos hilo finalizaron");



    }
}