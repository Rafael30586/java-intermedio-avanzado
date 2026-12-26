public class VideoJuego implements Comparable<VideoJuego>{
    private String titulo;
    private Float puntaje;

    public VideoJuego() {
    }

    public VideoJuego(String titulo, Float puntaje) {
        this.titulo = titulo;
        this.puntaje = puntaje;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Float getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(Float puntaje) {
        this.puntaje = puntaje;
    }

    @Override
    public int compareTo(VideoJuego o) {
        if(this.getPuntaje() > o.getPuntaje()){
            return 1;
        }else if(this.getPuntaje() < o.getPuntaje()){
            return -1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return this.getTitulo() + " Puntaje: " + this.getPuntaje();
    }
}
