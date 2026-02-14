package org.laura.videogame;
import org.laura.videogame.model.VideoGame;

public class Main {
    public static void main(String[] args) {
        VideoGame juego1=new VideoGame("free fire","aventura");
        VideoGame juego2=new VideoGame("cars","carreras");
        VideoGame juego3=new VideoGame("fornite","aventura");

        juego1.ContarHoras(3);
        juego2.ContarHoras(5);
        juego3.ContarHoras(10);

        juego2.marcarCompletado();
        juego1.mostrarInfoJuego();
        juego2.mostrarInfoJuego();
        juego3.mostrarInfoJuego();
    }
}
