package com.tallercollections.ejercicio01;

public class Libro {
    String titulo;
    String autor;
    int anio;
    String isbn;

    public Libro(String titulo, String autor, int anio, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + anio + ") ISBN:" + isbn;
    }
}
