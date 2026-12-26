public class Main {
    public static void main(String[] args) {
        ComparadorPuntajeDeVideoJuego cpvj = new ComparadorPuntajeDeVideoJuego();

        VideoJuego vj1 = new VideoJuego("Disgaea 5","RPG/Estrategia",9);
        VideoJuego vj2 = new VideoJuego("The Legend of Zelda OCarina of Time", "Aventura/Acción",10);

        System.out.println(cpvj.compare(vj1,vj2));
    }
}