package com.tallercollections.ejercicio10;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LinkedHashMap<String, Detalle> factura = new LinkedHashMap<>();
        addScan(factura, "A1","Manzana",1,new BigDecimal("0.50"));
        addScan(factura, "B2","Leche",2,new BigDecimal("1.20"));
        addScan(factura, "A1","Manzana",3,new BigDecimal("0.50"));

        BigDecimal subtotal = BigDecimal.ZERO;
        for (Map.Entry<String, Detalle> e : factura.entrySet()) {
            System.out.println(e.getValue());
            subtotal = subtotal.add(e.getValue().subtotal());
        }
        BigDecimal iva = subtotal.multiply(new BigDecimal("0.19"));
        BigDecimal total = subtotal.add(iva);
        System.out.println("\nSubtotal: " + subtotal + " IVA: " + iva + " Total: " + total);
    }

    private static void addScan(LinkedHashMap<String, Detalle> factura, String codigo, String nombre, int cantidad, BigDecimal precio) {
        if (factura.containsKey(codigo)) factura.get(codigo).sumar(cantidad);
        else factura.put(codigo, new Detalle(codigo, nombre, cantidad, precio));
    }
}
