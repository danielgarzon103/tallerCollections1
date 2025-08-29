package com.tallercollections.ejercicio02;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> cola = new LinkedList<>();

        cola.addLast("Estudiante1");
        cola.addLast("Estudiante2");
        cola.addLast("Estudiante3");

        // Turno preferencial
        cola.addFirst("EstudianteVIP");

        while (!cola.isEmpty()) {
            System.out.println("Atendiendo: " + cola.pollFirst());
        }
    }
}
