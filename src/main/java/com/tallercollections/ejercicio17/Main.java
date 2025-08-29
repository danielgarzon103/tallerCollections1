package com.tallercollections.ejercicio17;

import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) {
        ArrayDeque<Lote> cola = new ArrayDeque<>();
        cola.addLast(new Lote("Lote1"));
        cola.addLast(new Lote("Lote2"));
        cola.addFirst(new Lote("Urgente")); // inyectado al inicio

        System.out.println("Orden de ejecución:");
        while(!cola.isEmpty()) System.out.println(cola.pollFirst());
    }
}
