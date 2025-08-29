package com.tallercollections.ejercicio19;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Map<String, TreeSet<Integer>> index = new HashMap<>();
        add(index, "java", 1); add(index, "collections", 1); add(index, "java", 3); add(index, "java", 2);
        System.out.println("Páginas para 'java': " + index.get("java"));
    }

    private static void add(Map<String, TreeSet<Integer>> index, String palabra, int pagina) {
        index.putIfAbsent(palabra, new TreeSet<>());
        index.get(palabra).add(pagina);
    }
}
