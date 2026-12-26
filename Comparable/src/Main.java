import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        VideoJuego vj1 = new VideoJuego("Sonic 2", 9.3f);
        VideoJuego vj2 = new VideoJuego("Super Mario Bros 3", 9.7f);
        VideoJuego vj3 = new VideoJuego("Final Fantasy VII", 9.7f);

        System.out.println(vj2.compareTo(vj3));
        System.out.println(vj1.compareTo(vj2));

        ArrayList<VideoJuego> videoJuegos = new ArrayList<>();
        videoJuegos.add(vj1);
        videoJuegos.add(vj2);
        videoJuegos.add(vj3);

        VideoJuego vj4 = new VideoJuego("Red Dead Redemption 2", 9.5f);
        VideoJuego vj5 = new VideoJuego("Mass effect 2",9.8f);
        VideoJuego vj6 = new VideoJuego("TThe Legend of Zelda Skyward Sword", 9.1f);

        videoJuegos.add(vj4);
        videoJuegos.add(vj5);
        videoJuegos.add(vj6);

        System.out.println(videoJuegos);

        Collections.sort(videoJuegos);
        System.out.println(videoJuegos);
    }
}