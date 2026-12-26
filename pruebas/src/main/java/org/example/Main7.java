package org.example;

import java.util.Map;
import java.util.TreeMap;

public class Main7 {

    public static void main(String[] args){
        TreeMap<String, String> frutas = new TreeMap<>();

        frutas.put("naranja","naranja");
        frutas.put("frutilla","rojo");
        frutas.put("manzana roja","rojo");
        frutas.put("manzana verde", "verde");
        frutas.put("banana", "amarillo");
        frutas.put("limón","amarillo");
        frutas.put("uva tinta","violeta");
        frutas.put("uva blanca", "verde");
        frutas.put("mandarina", "naranja");
        frutas.put("mora","violeta");
        frutas.put("ciruela","violeta");

        frutas.forEach((k,v)-> System.out.println("El fruto llamado "+k+" es de color "+v)); // Las imprime ordenadas alfabéticamente por su clave
        System.out.println(frutas.firstKey());
    }
}
