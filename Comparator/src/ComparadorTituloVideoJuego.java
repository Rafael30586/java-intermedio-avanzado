import java.util.Comparator;

public class ComparadorTituloVideoJuego implements Comparator<VideoJuego> {

    @Override
    public int compare(VideoJuego o1, VideoJuego o2) {
        if(o1.getTitulo().length() < o2.getTitulo().length()){
            return -1;
        }else if(o1.getTitulo().length() > o2.getTitulo().length()){
            return 1;
        }
        return 0;
    }
}
