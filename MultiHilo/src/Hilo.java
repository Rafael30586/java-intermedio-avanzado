public class Hilo extends Thread{

    @Override
    public void run(){
        System.out.println("Hilo 1:"+1);
        System.out.println("Hilo 1:"+ 2);
        System.out.println("Hilo 1:"+ 3);
        System.out.println("Hilo 1:"+ 4);
        try {
            Thread.sleep(1000);
        }catch(Exception e){
            System.out.println("Ha ocurrido un error");
        }

        System.out.println("Hilo 1:"+ 5);
        System.out.println("Hilo 1:"+ 6);
        System.out.println("Hilo 1:"+ 7);
        System.out.println("Hilo 1:"+ 8);
        System.out.println("Hilo 1:"+ 9);
        System.out.println("Hilo 1:"+ 10);
    }
}
