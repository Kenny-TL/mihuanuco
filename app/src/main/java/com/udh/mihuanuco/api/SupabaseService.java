package com.udh.mihuanuco.api;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface SupabaseService {

    @GET("lugares?select=*&order=id")
    Call<List<LugarApi>> obtenerLugares();
}