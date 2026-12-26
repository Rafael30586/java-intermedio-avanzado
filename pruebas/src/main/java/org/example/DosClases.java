package org.example;


import static java.lang.Math.*; // Así se importan los métodos static de una clase

public class DosClases {

    public Double obtenerNumeroAleatorio(){
        return random() * 10;
    }
}

class $OtraClase{

    int $plata; // Las variables pueden comenzar con el signo $. Las clases también

    {
        System.out.println("Esto se puede hacer");
    }

    public int sumar(int a, int b){
        return a + b;
    }

    private int sumar(int a, int b, int c){
        return a + b + c;
    }

}

/*
Pueden haber dos clases en un mismo archivo, pero por lo menos una de ellas debe ser pública y su nombre debe coincidir con el nombre del archivo
*/