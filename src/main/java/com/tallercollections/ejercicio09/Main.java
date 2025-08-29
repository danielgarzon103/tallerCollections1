package com.tallercollections.ejercicio09;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Producto> inv = new HashMap<>();
        inv.put("P01", new Producto("P01","Martillo",5, new BigDecimal("25.50")));
        inv.put("P02", new Producto("P02","Clavo",0, new BigDecimal("0.10")));
        inv.put("P03", new Producto("P03","Taladro",2, new BigDecimal("120.00")));

        // actualizar stock
        Producto p = inv.get("P01");
        p.setStock(p.getStock() + 10);

        // consultar precio
        System.out.println("Precio P03: " + inv.get("P03").getPrecio());

        // listar faltantes
        System.out.println("\nFaltantes:");
        for (Producto pr : inv.values()) if (pr.getStock() == 0) System.out.println(pr);
    }
}
