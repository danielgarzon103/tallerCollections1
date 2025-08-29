package com.tallercollections.ejercicio18;

public class Cancion {
    private String titulo;
    public Cancion(String t){this.titulo=t;}
    public String getTitulo(){return titulo;}
    @Override public String toString(){return titulo;}
}
