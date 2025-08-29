package com.tallercollections.ejercicio07;

import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Curso> favoritos = new LinkedHashSet<>();
        Curso c1 = new Curso("C01","Java Básico");
        Curso c2 = new Curso("C02","Estructuras");
        Curso c3 = new Curso("C03","Bases de Datos");

        favoritos.add(c1);
        favoritos.add(c2);
        favoritos.add(c1); // duplicado ignorado
        favoritos.add(c3);

        System.out.println("Favoritos iniciales:");
        favoritos.forEach(System.out::println);

        favoritos.remove(c2);
        System.out.println("\nTras eliminar C02:");
        favoritos.forEach(System.out::println);

        favoritos.add(new Curso("C04","Redes"));
        System.out.println("\nTras añadir C04:");
        favoritos.forEach(System.out::println);
    }
}
