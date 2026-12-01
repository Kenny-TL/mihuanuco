package com.udh.mihuanuco.api;

import com.google.gson.annotations.SerializedName;

public class ResenaEnvio {

    @SerializedName("lugar_id")
    public Long lugarId;

    public String autor;
    public int calificacion;
    public String comentario;
}