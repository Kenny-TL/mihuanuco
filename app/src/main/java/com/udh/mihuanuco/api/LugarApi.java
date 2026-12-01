package com.udh.mihuanuco.api;

import android.content.Context;

import com.google.gson.annotations.SerializedName;
import com.udh.mihuanuco.model.Lugar;

public class LugarApi {

    public long id;
    public String nombre;
    public String categoria;
    public String ubicacion;
    public String descripcion;
    public String imagen;

    @SerializedName("hora_apertura")
    public int horaApertura;

    @SerializedName("hora_cierre")
    public int horaCierre;

    public Lugar aLugar(Context context) {
        String nombreImagen = (imagen != null) ? imagen : "";
        int recurso = context.getResources()
                .getIdentifier(nombreImagen, "drawable", context.getPackageName());

        return new Lugar(id, nombre, categoria, ubicacion, descripcion,
                recurso, horaApertura, horaCierre);
    }
}