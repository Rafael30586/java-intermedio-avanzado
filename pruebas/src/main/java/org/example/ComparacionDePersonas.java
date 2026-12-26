package org.example;

import java.util.Comparator;

public class ComparacionDePersonas implements Comparator<Persona> {

    @Override
    public int compare(Persona o1, Persona o2) {
        return (int)(o1.getDni() - o2.getDni());
    }
}
