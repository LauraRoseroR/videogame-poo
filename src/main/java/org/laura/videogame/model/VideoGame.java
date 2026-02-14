package org.laura.videogame.model;

public class VideoGame {
    String Titulo;
    String Genero;
    int hoursPlayer;
    boolean isCompleted;
    public VideoGame(String Titulo, String genero){
        this.Titulo=Titulo;
        this.Genero=genero;
        this.hoursPlayer=0;
        this.isCompleted=false;

    }
    public void ContarHoras(int hoursPlayer){
        this.hoursPlayer=this.hoursPlayer+hoursPlayer;
        System.out.println("Haz jugado "+hoursPlayer+" horas  y el numero total de horas jugadas es: "+this.hoursPlayer);

    }
    public void marcarCompletado(){
        this.isCompleted=true;

        System.out.println("felicidades haz completado el juego");
    }
    public void mostrarInfoJuego(){
        System.out.println("--------------Game info --------------");
        System.out.println("Titulo: "+this.Titulo);
        System.out.println("Genero: "+this.Genero);
        System.out.println("Horas jugadas: "+this.hoursPlayer);
        if (isCompleted==true){
            System.out.println("Juego completado");
        }
        else{
            System.out.println("Juego no completado");
        }
    }
}
