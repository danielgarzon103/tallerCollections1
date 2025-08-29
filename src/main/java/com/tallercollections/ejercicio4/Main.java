package com.tallercollections.ejercicio4;

import java.time.LocalDateTime;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Ticket> pq = new PriorityQueue<>(
                (a, b) -> {
                    int cmp = Integer.compare(b.prioridad(), a.prioridad());
                    if (cmp == 0) {
                        return a.fecha.compareTo(b.fecha);
                    }
                    return cmp;
                });

        pq.add(new Ticket("Error grave", "CRÍTICA", LocalDateTime.now().minusHours(2)));
        pq.add(new Ticket("Consulta básica", "BAJA", LocalDateTime.now().minusDays(1)));
        pq.add(new Ticket("Falla intermedia", "MEDIA", LocalDateTime.now().minusHours(3)));
        pq.add(new Ticket("Bug importante", "ALTA", LocalDateTime.now().minusMinutes(10)));

        while (!pq.isEmpty()) {
            System.out.println("Atendiendo: " + pq.poll());
        }
    }
}
