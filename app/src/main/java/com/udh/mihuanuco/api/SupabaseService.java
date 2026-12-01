package com.udh.mihuanuco.api;

import com.udh.mihuanuco.model.Propuesta;

import java.util.List;

import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Url;

public interface SupabaseService {

    @GET("lugares?select=*&order=id")
    Call<List<LugarApi>> obtenerLugares();

    @GET("resenas?select=id,autor,calificacion,comentario&order=creado_en")
    Call<List<ResenaApi>> obtenerResenas(@Query("lugar_id") String filtro);

    @GET("propuestas?select=*&order=id.desc")
    Call<List<Propuesta>> obtenerPropuestas();

    @POST("propuestas")
    Call<Void> crearPropuesta(@Body Propuesta propuesta);

    @PATCH("propuestas")
    Call<Void> editarPropuesta(@Query("id") String filtroId, @Body Propuesta propuesta);

    @DELETE("propuestas")
    Call<Void> eliminarPropuesta(@Query("id") String filtroId);

    @POST
    Call<Void> subirFoto(@Url String url, @Body RequestBody foto);

    @POST("resenas")
    Call<Void> crearResena(@Body ResenaEnvio resena);

    @PATCH("resenas")
    Call<Void> editarResena(@Query("id") String filtroId, @Body ResenaEnvio resena);

    @DELETE("resenas")
    Call<Void> eliminarResena(@Query("id") String filtroId);
}