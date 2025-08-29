package com.tallercollections.ejercicio16;

import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        PriorityQueue<Trabajo> pq = new PriorityQueue<>((a,b)->{
            if (a.getPaginas()!=b.getPaginas()) return Integer.compare(a.getPaginas(), b.getPaginas());
            return Long.compare(a.getTimestamp(), b.getTimestamp());
        });

        pq.add(new Trabajo("T1", 10));
        Thread.sleep(1);
        pq.add(new Trabajo("T2", 5));
        Thread.sleep(1);
        pq.add(new Trabajo("T3", 5));
        while (!pq.isEmpty()) System.out.println("Imprimiendo: "+pq.poll());
    }
}
