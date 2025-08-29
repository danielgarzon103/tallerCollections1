package com.tallercollections.ejercicio01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Libro> catalogo = new ArrayList<>();

        catalogo.add(new Libro("Libro A", "Autor1", 2001, "111"));
        catalogo.add(new Libro("Libro B", "Autor2", 2020, "222"));
        catalogo.add(new Libro("Libro C", "Autor1", 2015, "333"));
        catalogo.add(new Libro("Libro D", "Autor3", 2022, "444"));
        catalogo.add(new Libro("Libro E", "Autor4", 2019, "555"));
        catalogo.add(new Libro("Libro F", "Autor5", 2023, "666"));

        // Buscar por autor
        System.out.println("Libros de Autor1:");
        catalogo.stream().filter(l -> l.autor.equals("Autor1")).forEach(System.out::println);

        // Eliminar por ISBN
        catalogo.removeIf(l -> l.isbn.equals("222"));

        // Ordenar por año ascendente
        catalogo.sort(Comparator.comparingInt(l -> l.anio));
        System.out.println("\nOrdenados por año:");
        catalogo.forEach(System.out::println);

        // 5 más recientes
        System.out.println("\n5 más recientes:");
        catalogo.stream()
                .sorted((a, b) -> b.anio - a.anio)
                .limit(5)
                .forEach(System.out::println);
    }
}
