package com.udh.mihuanuco.model;

public class Lugar {

    private String nombre;
    private String categoria;
    private String ubicacion;
    private String descripcion;

    public Lugar(String nombre, String categoria, String ubicacion, String descripcion) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}