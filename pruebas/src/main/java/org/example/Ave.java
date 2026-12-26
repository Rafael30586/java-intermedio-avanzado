package org.example;

public class Ave extends Animal implements Vuelo {

    private int ojos = 4;
    @Override
    public void comer() {
        System.out.println("Come bichitos");
    }

    @Override
    public void volar() {
        System.out.println("Vuela con las alas");
    }

    public void mirar(){
        System.out.println("Miro con "+ojos+" ojos");
        System.out.println("O puedo mirar con "+super.ojos+" ojos");
    }
}
