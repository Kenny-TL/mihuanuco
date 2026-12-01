package com.udh.mihuanuco.model;

public class Resena {
    private long id;
    private String nombreLugar;
    private String autor;
    private int calificacion;
    private String comentario;

    public Resena(long id, String nombreLugar, String autor, int calificacion, String comentario) {
        this.id = id;
        this.nombreLugar = nombreLugar;
        this.autor = autor;
        this.calificacion = calificacion;
        this.comentario = comentario;
    }

    public long getId() {return id;}

    public void setId(long id) {this.id = id;}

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
