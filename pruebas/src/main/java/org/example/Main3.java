package org.example;

public class Main3 {

    int o = 1;

    public static void main(String[] args){
        String a = new String("Hola");
        String b = new String("Hola");
        String c = "Hola";
        String d = "Hola";

        System.out.println(a.equals(b)); // true
        System.out.println(b.equals(c)); // true
        System.out.println(a == b); // false
        System.out.println(b == c); //false
        System.out.println(c == d); // true

        StringBuilder e = new StringBuilder("Halo");

        e.append(" CE");

        System.out.println(e);

        Integer f = new Integer(45); // Este constructor está desaprobado y marcado para ser borrado
        Integer g = new Integer(45);
        Integer h = 45;
        Integer i = 45;
        int j = 45;

        System.out.println(f == g); // false
        System.out.println(f.equals(g)); // true
        System.out.println(h == i); // true
        System.out.println(g == j); // true
        System.out.println(g == i); // false

        long k = 10L;
        int l = 10;
        float m = 10.0f;
        double n = 10.000;
        System.out.println(k == l); // true
        System.out.println(m == n); // true
        System.out.println(k == n); // true

        int o = 2; // Puede haber dos variables con el mismo nombre si una es un atributo de clase y la otra está en un método

    }
}
