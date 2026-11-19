package com.udh.mihuanuco.model;

public class Resena {
    private String nombreLugar;
    private String autor;
    private int calificacion;
    private String comentario;

    public Resena(String nombreLugar, String autor, int calificacion, String comentario) {
        this.nombreLugar = nombreLugar;
        this.autor = autor;
        this.calificacion = calificacion;
        this.comentario = comentario;
    }

    public String getNombreLugar() {
        return nombreLugar;
    }

    public void setNombreLugar(String nombreLugar) {
        this.nombreLugar = nombreLugar;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
