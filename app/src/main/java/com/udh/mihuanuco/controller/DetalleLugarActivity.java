package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.mihuanuco.R;

public class DetalleLugarActivity extends AppCompatActivity {

    TextView txtNombre, txtCategoria, txtUbicacion, txtDescripcion;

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

        txtNombre = findViewById(R.id.txtDetalleNombre);
        txtCategoria = findViewById(R.id.txtDetalleCategoria);
        txtUbicacion = findViewById(R.id.txtDetalleUbicacion);
        txtDescripcion = findViewById(R.id.txtDetalleDescripcion);

        String nombre = getIntent().getStringExtra("nombre");
        String categoria = getIntent().getStringExtra("categoria");
        String ubicacion = getIntent().getStringExtra("ubicacion");
        String descripcion = getIntent().getStringExtra("descripcion");

        txtNombre.setText(nombre);
        txtCategoria.setText("Categoría: " + categoria);
        txtUbicacion.setText("Ubicación: " + ubicacion);
        txtDescripcion.setText(descripcion);
    }
}