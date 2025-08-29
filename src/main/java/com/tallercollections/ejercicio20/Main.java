package com.tallercollections.ejercicio20;

import java.math.BigDecimal;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        TreeMap<Integer, BigDecimal> tarifas = new TreeMap<>();
        tarifas.put(0, new BigDecimal("5.00"));    // hasta 1000kg -> 5.00 (example)
        tarifas.put(1000, new BigDecimal("10.00"));
        tarifas.put(2000, new BigDecimal("20.00"));

        int peso = 1500;
        Map.Entry<Integer, BigDecimal> entry = tarifas.floorEntry(peso);
        System.out.println("Tarifa para peso " + peso + " -> " + (entry != null ? entry.getValue() : "no aplica"));

        // demostrar ceilingEntry también
        int peso2 = 2500;
        Map.Entry<Integer, BigDecimal> ceil = tarifas.floorEntry(peso2);
        System.out.println("Tarifa para peso " + peso2 + " -> " + (ceil != null ? ceil.getValue() : "no aplica"));
    }
}
