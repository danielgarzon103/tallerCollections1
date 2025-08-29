package com.tallercollections.ejercicio14;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> correos = new HashSet<>();
        correos.add("user1@example.com");
        correos.add("user2@spam.com");
        correos.add("user3@domain.com");
        correos.add("user4@spam.com");

        Set<String> vetados = Set.of("spam.com");

        System.out.println("Antes: " + correos.size());
        Iterator<String> it = correos.iterator();
        while (it.hasNext()) {
            String c = it.next();
            String dominio = c.substring(c.indexOf('@')+1);
            if (vetados.contains(dominio)) it.remove();
        }
        System.out.println("Después: " + correos.size());
    }
}
