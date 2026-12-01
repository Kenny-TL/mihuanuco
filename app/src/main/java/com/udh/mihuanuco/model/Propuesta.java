package com.udh.mihuanuco.model;

import com.google.gson.annotations.SerializedName;

public class Propuesta {
    public Long id;
    public String nombre;
    public String ubicacion;
    public String descripcion;
    public String categoria;
    public String acceso;
    @SerializedName("foto_url")
    public String fotoUrl;

    @SerializedName("tiene_fotos")
    public boolean tieneFotos;

    public String estado;
}