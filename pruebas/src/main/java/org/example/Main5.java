package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main5 {

    public static void main(String[] args){
        List<Pais> paises = new ArrayList<>();
        List<String> nombresDePaises;

        paises.add(new Pais("argentina"));
        paises.add(new Pais("inglaterra"));
        paises.add(new Pais("corea del sur"));
        paises.add(new Pais("nueva zelanda"));

        nombresDePaises = paises.stream().map(MapperPais::obtenerNombre).collect(Collectors.toList());

        nombresDePaises.stream().forEach(System.out::println);

        boolean todosContienenEspacios = nombresDePaises.stream().allMatch(p -> p.contains(" "));
        System.out.println("¿Todos contienen espacios?: "+todosContienenEspacios); // false
        boolean algunosContienenEspacios = nombresDePaises.stream().anyMatch(p -> p.contains(" "));
        System.out.println("¿Algunos contienen espacios?: "+algunosContienenEspacios); // true

        System.out.println(nombresDePaises.get(2).contains("")); // Siempre da verdadero

        Pais alemania = new Pais("alemania");
        Pais alemania2 = new Pais("alemania");
        System.out.println(alemania.equals(alemania2));
        System.out.println(alemania.hashCode());
        System.out.println(alemania2.hashCode());
    }
}
