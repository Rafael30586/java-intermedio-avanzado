package org.example;

import java.util.Stack;

public class Main2 {
    public static void main(String[] args){
        Stack<Integer> pila = new Stack<>();
        pila.push(25);
        pila.push(91);
        pila.push(14);
        pila.push(51);

        System.out.println(pila);
        System.out.println(pila.peek());
        System.out.println(pila.pop());
        System.out.println(pila);
        System.out.println(pila.search(25));
        System.out.println(pila.search(14));
    }
}
