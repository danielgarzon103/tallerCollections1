package com.tallercollections.ejercicio15;

import java.util.Comparator;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Comparator<Deportista> cmp = Comparator.comparingInt(Deportista::getPuntaje).reversed()
                .thenComparing(Deportista::getApellido);
        TreeSet<Deportista> ranking = new TreeSet<>(cmp);

        ranking.add(new Deportista("Ana","Perez",90));
        ranking.add(new Deportista("Luis","Gomez",95));
        ranking.add(new Deportista("Marta","Alvarez",95));
        ranking.add(new Deportista("Jose","Lopez",80));

        ranking.stream().limit(10).forEach(System.out::println);
    }
}
