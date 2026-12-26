import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        executor.submit(new MiHilo("Kirby"));
        executor.submit(new MiHilo("Sonic"));
        Future<?> futuro = executor.submit(new MiHilo("Link"));
        try {
            futuro.get(); // Esto hace que tenga que esperar a que el hilo termine para continuar con los que siguen
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        executor.shutdown();

        ExecutorService executor2 = Executors.newCachedThreadPool();
        executor2.submit(new MiHilo("Samus"));
        executor2.submit(new MiHilo("Mario"));
        executor2.shutdown();

        ExecutorService executor3 = Executors.newFixedThreadPool(2);
        Future<String> futuro2 = executor3.submit(new MiTarea("Ken",5));
        executor3.submit(new MiTarea("Sub-Zero",10));

        try {
            System.out.println("El futuro 2 es: "+futuro2.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        System.out.println(futuro.isDone());


    }
}