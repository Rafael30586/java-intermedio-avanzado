public class Hilo extends Thread{

    @Override
    public void run(){
        for(int i = 1; i <= 100_000; i++){
            Main.counter.aumentar();
        }
    }
}
