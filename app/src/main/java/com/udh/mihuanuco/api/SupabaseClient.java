package com.udh.mihuanuco.api;

import com.udh.mihuanuco.BuildConfig;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class SupabaseClient {

    private static SupabaseService servicio;

    public static SupabaseService obtener() {
        if (servicio == null) {
            final String clave = BuildConfig.SUPABASE_KEY;

            OkHttpClient http = new OkHttpClient.Builder()
                    .addInterceptor(chain -> {
                        Request.Builder pedido = chain.request().newBuilder()
                                .addHeader("apikey", clave);
                        if (clave.startsWith("eyJ")) {
                            pedido.addHeader("Authorization", "Bearer " + clave);
                        }
                        return chain.proceed(pedido.build());
                    })
                    .build();

            String base = BuildConfig.SUPABASE_URL.replaceAll("/+$", "") + "/rest/v1/";

            servicio = new Retrofit.Builder()
                    .baseUrl(base)
                    .client(http)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(SupabaseService.class);
        }
        return servicio;
    }
}