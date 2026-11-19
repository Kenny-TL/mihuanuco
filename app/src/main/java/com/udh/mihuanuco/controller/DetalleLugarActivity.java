package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.mihuanuco.R;

public class DetalleLugarActivity extends AppCompatActivity {

    TextView tvNombre, tvCategoria, tvUbicacion, tvDescripcion, tvHorario;
    ImageView imgLugar;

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
    }
}