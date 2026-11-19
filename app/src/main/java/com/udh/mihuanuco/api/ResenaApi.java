package com.udh.mihuanuco.api;

import com.udh.mihuanuco.model.Resena;

public class ResenaApi {

    public String autor;
    public int calificacion;
    public String comentario;

    public Resena aResena(String nombreLugar) {
        return new Resena(nombreLugar, autor, calificacion, comentario);
    }
}