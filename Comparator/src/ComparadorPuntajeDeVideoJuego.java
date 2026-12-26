import java.util.Comparator;

public class ComparadorPuntajeDeVideoJuego implements Comparator<VideoJuego> {
    @Override
    public int compare(VideoJuego o1, VideoJuego o2) {
        if(o1.getPuntaje() < o2.getPuntaje()){
            return -1;
        }else if(o1.getPuntaje() > o2.getPuntaje()){
            return 1;
        }
        return 0;
    }

    @Override
    public boolean equals(Object obj) {
        return false;
    }
}
