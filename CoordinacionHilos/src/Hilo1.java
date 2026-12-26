public class Hilo1 extends Thread{

    @Override
    public void run() {
        // Main.hilo1Terminado = false;
        for(int i=0; i<=5; i++){
            System.out.println("Hilo 1: "+i);
        }
        // Main.hilo1Terminado = true;
    }
}
