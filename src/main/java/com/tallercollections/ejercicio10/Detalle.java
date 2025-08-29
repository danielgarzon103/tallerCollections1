package com.tallercollections.ejercicio10;

import java.math.BigDecimal;

public class Detalle {
    private String codigo;
    private String nombre;
    private int cantidad;
    private BigDecimal precioUnit;

    public Detalle(String codigo, String nombre, int cantidad, BigDecimal precioUnit) {
        this.codigo = codigo; this.nombre = nombre; this.cantidad = cantidad; this.precioUnit = precioUnit;
    }

    public void sumar(int q) { this.cantidad += q; }
    public BigDecimal subtotal() { return precioUnit.multiply(java.math.BigDecimal.valueOf(cantidad)); }

    @Override
    public String toString() {
        return codigo + " " + nombre + " x" + cantidad + " @ " + precioUnit + " -> " + subtotal();
    }
}
