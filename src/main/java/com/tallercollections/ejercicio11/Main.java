package com.tallercollections.ejercicio11;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        TreeMap<LocalDate, List<Actividad>> agenda = new TreeMap<>();
        addActividad(agenda, LocalDate.now(), new Actividad("Entrega T1"));
        addActividad(agenda, LocalDate.now().plusDays(2), new Actividad("Parcial"));
        addActividad(agenda, LocalDate.now().plusDays(5), new Actividad("Entrega T2"));

        LocalDate hoy = LocalDate.now();
        LocalDate proxKey = agenda.ceilingKey(hoy);
        System.out.println("Próxima fecha con actividad: " + proxKey + " -> " + agenda.get(proxKey));

        LocalDate desde = hoy;
        LocalDate hasta = hoy.plusDays(7);
        NavigableMap<LocalDate, List<Actividad>> sub = agenda.subMap(desde, true, hasta, true);
        System.out.println("\nReporte " + desde + " a " + hasta + ":");
        sub.forEach((k,v)-> System.out.println(k + " -> " + v));
    }

    private static void addActividad(TreeMap<LocalDate, List<Actividad>> agenda, LocalDate fecha, Actividad a) {
        agenda.putIfAbsent(fecha, new ArrayList<>());
        agenda.get(fecha).add(a);
    }
}
