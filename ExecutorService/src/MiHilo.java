public class MiHilo implements Runnable{

    private String nombre;
    public MiHilo(String nombre){
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for(int i=0;i<15;i++){
            System.out.println("Contador: "+i+" del hilo: "+nombre);
        }
    }
}
