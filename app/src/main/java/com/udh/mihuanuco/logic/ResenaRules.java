package com.udh.mihuanuco.logic;

public class ResenaRules {

    public static final int COMENTARIO_MIN = 5;
    public static final int COMENTARIO_MAX = 500;

    public static String validar(int calificacion, String comentario) {
        if (calificacion < 1 || calificacion > 5) {
            return "Elige una calificación de 1 a 5 estrellas";
        }
        if (comentario.length() < COMENTARIO_MIN || comentario.length() > COMENTARIO_MAX) {
            return "El comentario debe tener entre 5 y 500 caracteres";
        }
        return null;
    }
}