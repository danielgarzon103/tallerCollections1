package com.tallercollections.ejercicio3;

public class Operacion {
    String descripcion;

    Operacion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
