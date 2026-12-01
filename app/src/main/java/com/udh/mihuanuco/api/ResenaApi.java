package com.udh.mihuanuco.api;

import com.udh.mihuanuco.model.Resena;

public class ResenaApi {

    public long id;
    public String autor;
    public int calificacion;
    public String comentario;

    public Resena aResena(String nombreLugar) {
        return new Resena(id, nombreLugar, autor, calificacion, comentario);
    }
}