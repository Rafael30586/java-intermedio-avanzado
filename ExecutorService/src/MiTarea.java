import java.util.concurrent.Callable;

public class MiTarea implements Callable<String> {

    private String nombre;
    private int numeroFinal;
    private int contador = 0;

    public MiTarea(String nombre, int numeroFinal){
        this.nombre = nombre;
        this.numeroFinal = numeroFinal;
    }

    @Override
    public String call() throws Exception {
        if(numeroFinal>0){
            for(;contador<numeroFinal; contador++){

            }
        }else if(numeroFinal<0){
            for(;contador>numeroFinal; contador--){

            }
        }else{
            throw new RuntimeException();
        }
        return "El  numero final es: "+contador;
    }
}
