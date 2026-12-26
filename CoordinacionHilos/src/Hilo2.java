public class Hilo2 extends Thread{


    @Override
    public void run() {
        // Main.hilo2Terminado = false;
        for(char i='A'; i<'E'; i++){
            System.out.println("Hilo 2: "+i);
        }
        // Main.hilo2Terminado = true;
    }
}
