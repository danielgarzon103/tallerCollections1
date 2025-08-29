package com.tallercollections.ejercicio08;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reunion implements Comparable<Reunion> {
    private LocalDateTime fecha;
    private String asunto;
    public Reunion(LocalDateTime fecha, String asunto) { this.fecha = fecha; this.asunto = asunto; }
    public LocalDateTime getFecha() { return fecha; }
    public String getAsunto() { return asunto; }
    @Override
    public int compareTo(Reunion o) { return this.fecha.compareTo(o.fecha); }
    @Override
    public String toString() {
        return fecha.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + " - " + asunto;
    }
}
