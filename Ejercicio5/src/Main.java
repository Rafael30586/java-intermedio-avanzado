public class Main {
    public static Counter counter = new Counter();
    public static void main(String[] args) {

        Hilo hilo = new Hilo();
        hilo.start();
        for(int i = 1; i <= 100_000; i++){
            counter.aumentar();
        }

        try {
            hilo.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("El valor del contador es: "+counter.getCount());
    }
}