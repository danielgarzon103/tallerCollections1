package com.tallercollections.ejercicio16;

import java.time.Instant;

public class Trabajo {
    private String id;
    private int paginas;
    private long timestamp;

    public Trabajo(String id, int paginas) {
        this.id = id; this.paginas = paginas; this.timestamp = Instant.now().toEpochMilli();
    }
    public String getId(){return id;}
    public int getPaginas(){return paginas;}
    public long getTimestamp(){return timestamp;}
    @Override public String toString(){return id+" ("+paginas+"p)";}
}
