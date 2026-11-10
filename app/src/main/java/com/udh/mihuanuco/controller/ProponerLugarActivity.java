package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.mihuanuco.R;

public class ProponerLugarActivity extends AppCompatActivity {

    EditText edtNombreLugar, edtUbicacion, edtDescripcion;
    Spinner spCategoria;
    RadioGroup rgAcceso;
    CheckBox chkConfirmacion;
    Switch swFotografias;
    Button btnEnviarPropuesta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_proponer_lugar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNombreLugar = findViewById(R.id.edtNombreLugar);
        edtUbicacion = findViewById(R.id.edtUbicacion);
        edtDescripcion = findViewById(R.id.edtDescripcion);
        spCategoria = findViewById(R.id.spCategoria);
        rgAcceso = findViewById(R.id.rgAcceso);
        chkConfirmacion = findViewById(R.id.chkConfirmacion);
        swFotografias = findViewById(R.id.swFotografias);
        btnEnviarPropuesta = findViewById(R.id.btnEnviarPropuesta);

        btnEnviarPropuesta.setOnClickListener(v -> enviarPropuesta());
    }

    private void enviarPropuesta() {

        String nombre = edtNombreLugar.getText().toString().trim();
        String ubicacion = edtUbicacion.getText().toString().trim();
        String descripcion = edtDescripcion.getText().toString().trim();

        if (nombre.isEmpty()) {
            edtNombreLugar.setError("Ingrese el nombre del lugar");
            edtNombreLugar.requestFocus();
            return;
        }

        if (ubicacion.isEmpty()) {
            edtUbicacion.setError("Ingrese la ubicación");
            edtUbicacion.requestFocus();
            return;
        }

        if (descripcion.isEmpty()) {
            edtDescripcion.setError("Ingrese una descripción");
            edtDescripcion.requestFocus();
            return;
        }

        if (spCategoria.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Seleccione una categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        if (rgAcceso.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Seleccione el tipo de acceso", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!chkConfirmacion.isChecked()) {
            Toast.makeText(this, "Debe confirmar la información", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Propuesta enviada correctamente", Toast.LENGTH_LONG).show();
    }
}