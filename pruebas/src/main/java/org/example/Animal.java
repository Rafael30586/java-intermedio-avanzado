package org.example;

public abstract class Animal {

    protected final int ojos = 2;

    public abstract void comer();

    public void respirar(){
        System.out.println("Consume oxígeno");
    }
}
