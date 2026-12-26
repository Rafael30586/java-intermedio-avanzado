package org.example;

import java.util.*;

public class Main4 {

    public static void main(String[] args){
        List<Persona> personas = new ArrayList<>();

        personas.add(new Persona(34102722L,"Camila","Alvarez",1.56f,54));
        personas.add(new Persona(43009164L,"Mario","Rodriguez",1.85f,90));
        personas.add(new Persona(20194771L,"Juan","Ruttili",1.73f,75));
        personas.add(new Persona(35766710L,"Olga","Muller",1.60f,65));

        Iterator<Persona> personasIt = personas.iterator();

        while (personasIt.hasNext()){
            if(personasIt.next().getNombre().equals("Olga")){
                personasIt.remove();
            }
        }

        for(Persona p : personas){
            System.out.println(p);
        }
        System.out.println("----------------------------------------------------------------------");
        ComparacionDePersonas cdp = new ComparacionDePersonas();

        Collections.sort(personas,cdp); // Ordenando elementos de la lista de acuerdo al DNI gracias al comparator

        personas.stream().forEach(p -> System.out.println(p));
        System.out.println("----------------------------------------------------------------------");
        Persona p1 = new Persona(43009164L,"Mario","Rodriguez",1.85f,90);
        System.out.println(p1.hashCode());
        System.out.println(personas.get(2).hashCode());
        System.out.println(p1.equals(personas.get(2)));

        personas.removeIf( p -> p.getNombre().startsWith("Cam"));
        System.out.println("-----------------------------------------------------------------------");
        personas.forEach(System.out::println);

    }
}
