public class VideoJuego {
    private String titulo;
    private String genero;
    private int puntaje;

    public VideoJuego() {
    }

    public VideoJuego(String titulo, String genero, int puntaje) {
        this.titulo = titulo;
        this.genero = genero;
        this.puntaje = puntaje;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }
}
