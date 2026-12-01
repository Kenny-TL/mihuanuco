package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.api.ResenaApi;
import com.udh.mihuanuco.api.ResenaEnvio;
import com.udh.mihuanuco.api.SupabaseClient;
import com.udh.mihuanuco.logic.ResenaRules;
import com.udh.mihuanuco.model.Resena;
import com.udh.mihuanuco.view.ResenaAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleLugarActivity extends AppCompatActivity {

    TextView tvNombre, tvCategoria, tvUbicacion, tvDescripcion, tvHorario, tvPromedio, tvSinResenas;
    ImageView imgLugar;
    RatingBar rbPromedio;
    RecyclerView rvResenas;
    ResenaAdapter adapter;
    String nombre;

    Button btnEscribirResena;
    long lugarId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle_lugar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvNombre = findViewById(R.id.tvDetalleNombre);
        tvCategoria = findViewById(R.id.tvDetalleCategoria);
        tvUbicacion = findViewById(R.id.tvDetalleUbicacion);
        tvDescripcion = findViewById(R.id.tvDetalleDescripcion);
        imgLugar = findViewById(R.id.imgDetalleLugar);
        tvHorario = findViewById(R.id.tvDetalleHorario);

        rbPromedio = findViewById(R.id.rbPromedio);
        tvPromedio = findViewById(R.id.tvPromedio);
        tvSinResenas = findViewById(R.id.tvSinResenas);
        rvResenas = findViewById(R.id.rvResenas);
        btnEscribirResena = findViewById(R.id.btnEscribirResena);

        nombre = getIntent().getStringExtra("nombre");
        String categoria = getIntent().getStringExtra("categoria");
        String ubicacion = getIntent().getStringExtra("ubicacion");
        String descripcion = getIntent().getStringExtra("descripcion");
        int imagen = getIntent().getIntExtra("imagen", 0);
        int horaApertura = getIntent().getIntExtra("horaApertura", 0);
        int horaCierre = getIntent().getIntExtra("horaCierre", 24);
        lugarId = getIntent().getLongExtra("id", -1);

        tvNombre.setText(nombre);
        tvCategoria.setText("Categoría: " + categoria);
        tvUbicacion.setText("Ubicación: " + ubicacion);
        if (horaApertura == 0 && horaCierre == 24) {
            tvHorario.setText("Horario: abierto las 24 horas");
        } else {
            tvHorario.setText("Horario: " + horaApertura + ":00 - " + horaCierre + ":00");
        }
        tvDescripcion.setText("Descripción: \n" + descripcion);
        imgLugar.setImageResource(imagen);

        adapter = new ResenaAdapter(this, new ArrayList<>());
        rvResenas.setLayoutManager(new LinearLayoutManager(this));
        rvResenas.setAdapter(adapter);
        btnEscribirResena.setOnClickListener(v -> mostrarDialogo(null));
        adapter.setOyente(resena ->
                new AlertDialog.Builder(this)
                        .setTitle("Reseña de " + resena.getAutor())
                        .setItems(new String[]{"Editar", "Eliminar"}, (d, op) -> {
                            if (op == 0) mostrarDialogo(resena);
                            else confirmarEliminar(resena);
                        })
                        .show());
        cargarResenas();
    }

    private void cargarResenas() {
        SupabaseClient.obtener().obtenerResenas("eq." + lugarId)
                .enqueue(new Callback<List<ResenaApi>>() {
                    @Override
                    public void onResponse(Call<List<ResenaApi>> call, Response<List<ResenaApi>> r) {
                        if (r.isSuccessful() && r.body() != null) {
                            ArrayList<Resena> lista = new ArrayList<>();
                            for (ResenaApi api : r.body()) {
                                lista.add(api.aResena(nombre));
                            }
                            adapter.actualizar(lista);
                            mostrarPromedio(lista);
                        } else {
                            Toast.makeText(DetalleLugarActivity.this,
                                    "Error del servidor: " + r.code(), Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<List<ResenaApi>> call, Throwable t) {
                        Toast.makeText(DetalleLugarActivity.this,
                                "No se pudieron cargar las reseñas", Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void mostrarPromedio(ArrayList<Resena> lista) {
        if (lista.isEmpty()) {
            tvSinResenas.setVisibility(View.VISIBLE);
            rvResenas.setVisibility(View.GONE);
            rbPromedio.setRating(0);
            tvPromedio.setText("0.0 (0 reseñas)");
        } else {
            tvSinResenas.setVisibility(View.GONE);
            rvResenas.setVisibility(View.VISIBLE);
            float suma = 0;
            for (Resena r : lista) suma += r.getCalificacion();
            float promedio = suma / lista.size();
            rbPromedio.setRating(promedio);
            tvPromedio.setText(String.format("%.1f (%d reseñas)", promedio, lista.size()));
        }
    }

    private void mostrarDialogo(Resena existente) {
        View vista = getLayoutInflater().inflate(R.layout.resena, null);
        EditText edtAutor = vista.findViewById(R.id.edtAutorResena);
        RatingBar rb = vista.findViewById(R.id.rbNuevaResena);
        EditText edt = vista.findViewById(R.id.edtNuevaResena);

        if (existente != null) {
            edtAutor.setVisibility(View.GONE);
            rb.setRating(existente.getCalificacion());
            edt.setText(existente.getComentario());
        }

        AlertDialog dialogo = new AlertDialog.Builder(this)
                .setTitle(existente == null ? "Escribir reseña" : "Editar reseña")
                .setView(vista)
                .setPositiveButton(existente == null ? "Publicar" : "Guardar", null)
                .setNegativeButton("Cancelar", null)
                .create();
        dialogo.show();

        dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            int calificacion = (int) rb.getRating();
            String comentario = edt.getText().toString().trim();

            String error = ResenaRules.validar(calificacion, comentario);
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                return;
            }

            ResenaEnvio envio = new ResenaEnvio();
            envio.calificacion = calificacion;
            envio.comentario = comentario;

            if (existente == null) {
                String autor = edtAutor.getText().toString().trim();
                envio.lugarId = lugarId;
                envio.autor = autor.isEmpty() ? "Visitante" : autor;
                SupabaseClient.obtener().crearResena(envio)
                        .enqueue(respuesta("Reseña publicada"));
            } else {
                SupabaseClient.obtener().editarResena("eq." + existente.getId(), envio)
                        .enqueue(respuesta("Reseña actualizada"));
            }
            dialogo.dismiss();
        });
    }

    private void confirmarEliminar(Resena r) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar reseña")
                .setMessage("¿Seguro que deseas eliminar esta reseña?")
                .setPositiveButton("Eliminar", (d, w) ->
                        SupabaseClient.obtener().eliminarResena("eq." + r.getId())
                                .enqueue(respuesta("Reseña eliminada")))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private Callback<Void> respuesta(String mensajeOk) {
        return new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> r) {
                if (r.isSuccessful()) {
                    Toast.makeText(DetalleLugarActivity.this, mensajeOk, Toast.LENGTH_SHORT).show();
                    cargarResenas();
                } else {
                    Toast.makeText(DetalleLugarActivity.this,
                            "Error del servidor: " + r.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(DetalleLugarActivity.this, "Sin conexión", Toast.LENGTH_LONG).show();
            }
        };
    }
}