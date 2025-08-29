package com.tallercollections.ejercicio06;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> huellas = new HashSet<>();
        String[] intentos = {"ID1","ID2","ID1","ID3","ID2"};
        for (String id : intentos) {
            boolean nuevo = huellas.add(id);
            System.out.println(id + (nuevo ? " registrado" : " ya existente"));
        }
        System.out.println("Tamaño del set: " + huellas.size());
    }
}
