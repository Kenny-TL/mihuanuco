package com.udh.mihuanuco.api;

import com.udh.mihuanuco.model.Propuesta;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface SupabaseService {

    @GET("lugares?select=*&order=id")
    Call<List<LugarApi>> obtenerLugares();

    @GET("resenas?select=autor,calificacion,comentario,lugares!inner(nombre)&order=creado_en")
    Call<List<ResenaApi>> obtenerResenas(@Query("lugares.nombre") String filtro);

    @GET("propuestas?select=*&order=id.desc")
    Call<List<Propuesta>> obtenerPropuestas();

    @POST("propuestas")
    Call<Void> crearPropuesta(@Body Propuesta propuesta);

    @PATCH("propuestas")
    Call<Void> editarPropuesta(@Query("id") String filtroId, @Body Propuesta propuesta);

    @DELETE("propuestas")
    Call<Void> eliminarPropuesta(@Query("id") String filtroId);
}