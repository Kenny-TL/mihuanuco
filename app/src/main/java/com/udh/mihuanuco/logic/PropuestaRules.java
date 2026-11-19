package com.udh.mihuanuco.logic;

public class PropuestaRules {

    public static final int NOMBRE_MIN = 3;
    public static final int NOMBRE_MAX = 60;
    public static final int DESCRIPCION_MIN = 20;

    public static String validar(String nombre, String descripcion) {
        if (nombre.length() < NOMBRE_MIN || nombre.length() > NOMBRE_MAX) {
            return "El nombre debe tener entre 3 y 60 caracteres";
        }
        if (descripcion.length() < DESCRIPCION_MIN) {
            return "La descripción debe tener al menos 20 caracteres";
        }
        return null;
    }

    public static boolean puedeModificar(String estado) {
        return "Pendiente".equals(estado);
    }
}