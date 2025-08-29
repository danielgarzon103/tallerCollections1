package com.tallercollections.ejercicio13;

public class Main {
    public static void main(String[] args) {
        LRUCache<String,String> cache = new LRUCache<>(3);
        cache.put("a","1"); cache.put("b","2"); cache.put("c","3");
        cache.get("a"); // promueve a
        cache.put("d","4"); // expulsa b
        System.out.println("Contenido cache: " + cache.keySet());
    }
}
