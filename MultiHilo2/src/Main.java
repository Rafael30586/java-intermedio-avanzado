public class Main {
    public static void main(String[] args) {

        Hilo hilo = new Hilo();

        Thread h1 = new Thread(hilo);

        h1.start();
        for(char i = 'a'; i <= 'g'; i++){
            System.out.println("Hilo main: "+i);
        }
    }
}