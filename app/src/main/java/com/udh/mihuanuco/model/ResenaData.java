/* package com.udh.mihuanuco.model;

import java.util.ArrayList;

public class ResenaData {

    public static ArrayList<Resena> obtenerResenas(String nombreLugar) {

        ArrayList<Resena> todas = new ArrayList<>();

        todas.add(new Resena("Kotosh", "María", 5, "Un lugar lleno de historia, muy bien cuidado."));
        todas.add(new Resena("Kotosh", "Carlos", 4, "Vale la pena la visita, mejor ir temprano."));
        todas.add(new Resena("Plaza de Armas de Huánuco", "Lucía", 4, "Ideal para pasear en la tarde."));
        todas.add(new Resena("Plaza de Armas de Huánuco", "Diego", 3, "Bonita, pero a veces hay mucha gente."));
        todas.add(new Resena("Cueva de las Lechuzas", "Ana", 5, "Impresionante, hay que ir con guía."));
        todas.add(new Resena("Bella Durmiente", "Jorge", 5, "Las vistas son increíbles."));

        ArrayList<Resena> delLugar = new ArrayList<>();
        for (Resena r : todas) {
            if (r.getNombreLugar().equals(nombreLugar)) {
                delLugar.add(r);
            }
        }

        return delLugar;
    }
} */