package com.tallercollections.ejercicio18;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<Cancion> lista = new LinkedList<>();
        lista.add(new Cancion("A")); lista.add(new Cancion("B")); lista.add(new Cancion("C")); lista.add(new Cancion("D"));

        int cursor = 0;
        System.out.println("Actual: "+lista.get(cursor));
        cursor++; System.out.println("Siguiente: "+lista.get(cursor));
        cursor--; System.out.println("Anterior: "+lista.get(cursor));

        // mover canción de índice 1 a 3
        Cancion temp = lista.remove(1);
        lista.add(3, temp);
        System.out.println("Lista tras mover: "+lista);
    }
}
