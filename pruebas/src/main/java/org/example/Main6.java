package org.example;


public class Main6 {
    public static void main(String[] args){
        int a = 5;
        System.out.println("a: "+a++);
        System.out.println("a: "+a);
        System.out.println("a: "+ ++a);
        System.out.println("a: "+a--);
        System.out.println("a: "+a);
        System.out.println("---------------------------------------------------------");
        char b = 1003; // Asigna uno de varios símbolos raros cuando se coloca un valor grande a un char
        System.out.println("b: "+b);
        System.out.println("---------------------------------------------------------");
        long c = 0b10; // Es dos en binario
        System.out.println("c: "+c);
        c = 0b101; // Cinco en binario
        System.out.println("c: "+c);
        c = 0b10100; // Veinte en binario
        System.out.println("c: "+c);
        System.out.println("---------------------------------------------------------");
        long d = 0x45; // 69 en hexadecimal. Es de 1 hasta F
        System.out.println("d: "+d);
    }
}
