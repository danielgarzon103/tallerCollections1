package com.tallercollections.ejercicio4;

import java.time.LocalDateTime;

public class Ticket {
    String descripcion;
    String severidad; // CRÍTICA, ALTA, MEDIA, BAJA
    LocalDateTime fecha;

    Ticket(String descripcion, String severidad, LocalDateTime fecha) {
        this.descripcion = descripcion;
        this.severidad = severidad;
        this.fecha = fecha;
    }

    int prioridad() {
        return switch (severidad) {
            case "CRÍTICA" -> 4;
            case "ALTA" -> 3;
            case "MEDIA" -> 2;
            case "BAJA" -> 1;
            default -> 0;
        };
    }

    @Override
    public String toString() {
        return "[" + severidad + "] " + descripcion + " - " + fecha;
    }
}
