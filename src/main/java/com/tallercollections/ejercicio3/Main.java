package com.tallercollections.ejercicio3;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Operacion> historial = new Stack<>();

        historial.push(new Operacion("Rotar"));
        historial.push(new Operacion("Recortar"));
        historial.push(new Operacion("Brillo+"));
        historial.push(new Operacion("Contraste"));

        System.out.println("Historial completo: " + historial);

        for (int i = 0; i < 3; i++) {
            if (!historial.isEmpty()) {
                System.out.println("Deshaciendo: " + historial.pop());
            }
        }

        System.out.println("Estado final: " + historial);
    }
}
