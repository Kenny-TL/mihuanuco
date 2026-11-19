package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.model.Resena;
import com.udh.mihuanuco.model.ResenaData;
import com.udh.mihuanuco.view.ResenaAdapter;

import java.util.ArrayList;

public class DetalleLugarActivity extends AppCompatActivity {

    TextView tvNombre, tvCategoria, tvUbicacion, tvDescripcion, tvHorario, tvPromedio, tvSinResenas;
    ImageView imgLugar;
    RatingBar rbPromedio;          // <- nuevas
    RecyclerView rvResenas;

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

        String nombre = getIntent().getStringExtra("nombre");
        String categoria = getIntent().getStringExtra("categoria");
        String ubicacion = getIntent().getStringExtra("ubicacion");
        String descripcion = getIntent().getStringExtra("descripcion");
        int imagen = getIntent().getIntExtra("imagen", 0);
        int horaApertura = getIntent().getIntExtra("horaApertura", 0);
        int horaCierre = getIntent().getIntExtra("horaCierre", 24);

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

        ArrayList<Resena> resenas = ResenaData.obtenerResenas(nombre);

        rvResenas.setLayoutManager(new LinearLayoutManager(this));
        rvResenas.setAdapter(new ResenaAdapter(this, resenas));

        if (resenas.isEmpty()) {
            tvSinResenas.setVisibility(View.VISIBLE);
            rvResenas.setVisibility(View.GONE);
        } else {
            float suma = 0;
            for (Resena r : resenas) {
                suma += r.getCalificacion();
            }
            float promedio = suma / resenas.size();

            rbPromedio.setRating(promedio);
            tvPromedio.setText(String.format("%.1f (%d reseñas)", promedio, resenas.size()));
        }
    }
}