package com.tallercollections.ejercicio12;

import java.util.Hashtable;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Hashtable<String, Integer> cont = new Hashtable<>();
        String[] usuarios = {"u1","u2","u1","u3","u2","u1"};
        for (String u : usuarios) {
            cont.put(u, cont.getOrDefault(u, 0) + 1);
        }
        System.out.println("Contadores: " + cont);

        // Top 3
        cont.entrySet().stream()
            .sorted((a,b) -> b.getValue()-a.getValue())
            .limit(3)
            .forEach(e-> System.out.println("Top: "+e.getKey()+" -> "+e.getValue()));

        System.out.println("\nNota: Hashtable es sincronizada y segura para hilos; HashMap no lo es por defecto.");
    }
}
