package org.example;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<Integer> numeros = new TreeSet<>();

        numeros.add(419);
        numeros.add(151);
        numeros.add(673);
        numeros.add(230);
        numeros.add(382);
        numeros.add(151); // No se añade porque está repetido

        System.out.println(numeros);
        System.out.println(numeros.ceiling(156)); // Devuelve el número más grande y más cercano al pasado como argumento
        System.out.println(numeros.contains(419));
        System.out.println(numeros.first()); // Devuelve el número más chico
        System.out.println(numeros.floor(359)); // Devuelve el valor más grande que esté por debajo del argumento
        System.out.println(numeros.descendingSet());
        System.out.println(numeros.headSet(540)); // Devuelve un SortedSet con los elementos que sean menores al argumento
        System.out.println(numeros.last());
    }
}