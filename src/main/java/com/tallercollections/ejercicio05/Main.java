package com.tallercollections.ejercicio05;

import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) {
        ArrayDeque<String> atras = new ArrayDeque<>();
        ArrayDeque<String> adelante = new ArrayDeque<>();
        String paginaActual = "Inicio";

        System.out.println("Página actual: " + paginaActual);

        atras.push(paginaActual);
        paginaActual = "Google";
        adelante.clear();

        atras.push(paginaActual);
        paginaActual = "YouTube";
        adelante.clear();

        adelante.push(paginaActual);
        paginaActual = atras.pop();
        System.out.println("Atrás → " + paginaActual);

        atras.push(paginaActual);
        paginaActual = adelante.pop();
        System.out.println("Adelante → " + paginaActual);
    }
}
