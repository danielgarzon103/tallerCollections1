package com.tallercollections.ejercicio08;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        TreeSet<Reunion> reuniones = new TreeSet<>();
        reuniones.add(new Reunion(LocalDateTime.of(LocalDate.now(), LocalTime.of(10,0)), "Standup"));
        reuniones.add(new Reunion(LocalDateTime.of(LocalDate.now().plusDays(3), LocalTime.of(15,0)), "Planning"));
        reuniones.add(new Reunion(LocalDateTime.of(LocalDate.now().plusDays(10), LocalTime.of(9,0)), "Retrospectiva"));

        System.out.println("Primera reunión: " + reuniones.first());
        System.out.println("Última reunión: " + reuniones.last());

        LocalDate today = LocalDate.now();
        YearMonth ym = YearMonth.from(today);
        LocalDate end = ym.atEndOfMonth();
        LocalDateTime inicio = today.atStartOfDay();
        LocalDateTime finMes = end.atTime(23,59);

        NavigableSet<Reunion> rango = reuniones.subSet(new Reunion(inicio, ""), true, new Reunion(finMes, ""), true);
        System.out.println("\nReuniones hoy-fin de mes:");
        rango.forEach(System.out::println);
    }
}
