package org.example;

public class Main9 {
    public static void main(String[] args){

        Charla charla = () -> "Hola";

        String saludo = charla.hablar();

        System.out.println(saludo);

    }

    class Subclase implements Charla{

        @Override
        public String hablar() {
            return "";
        }
    }
}
