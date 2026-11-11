package com.udh.mihuanuco.controller;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.mihuanuco.R;

public class LoginActivity extends AppCompatActivity {

    EditText edtCorreo, edtContrasena;
    Button btnIngresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtCorreo = findViewById(R.id.edtCorreo);
        edtContrasena = findViewById(R.id.edtContrasena);
        btnIngresar = findViewById(R.id.btnIngresar);

        btnIngresar.setOnClickListener(v -> ingresoUsuario());
    }

    private void ingresoUsuario() {
        String correo = edtCorreo.getText().toString().trim();
        String contrasena = edtContrasena.getText().toString().trim();

        if (correo.isEmpty()) {
            edtCorreo.setError("Ingrese su correo");
            edtCorreo.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.setError("Ingrese un correo válido");
            edtCorreo.requestFocus();
            return;
        }

        if (contrasena.isEmpty()) {
            edtContrasena.setError("Ingrese una contraseña");
            edtContrasena.requestFocus();
            return;
        }

        if (contrasena.length() < 6) {
            edtContrasena.setError("Mínimo 6 caracteres");
            edtContrasena.requestFocus();
            return;
        }

        Toast.makeText(this, "Ingreso completado correctamente", Toast.LENGTH_LONG).show();

        Intent intent = new Intent(LoginActivity.this, LugaresActivity.class);
        startActivity(intent);
    }

}