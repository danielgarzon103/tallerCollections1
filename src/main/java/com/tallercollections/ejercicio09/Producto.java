package com.tallercollections.ejercicio09;

import java.math.BigDecimal;

public class Producto {
    private String codigo;
    private String nombre;
    private int stock;
    private BigDecimal precio;

    public Producto(String codigo, String nombre, int stock, BigDecimal precio) {
        this.codigo = codigo; this.nombre = nombre; this.stock = stock; this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public BigDecimal getPrecio() { return precio; }

    public void setStock(int s) { this.stock = s; }
    public void setPrecio(BigDecimal p) { this.precio = p; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " stock:" + stock + " precio:" + precio;
    }
}
