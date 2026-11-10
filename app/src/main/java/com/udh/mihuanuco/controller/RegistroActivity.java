package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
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

public class RegistroActivity extends AppCompatActivity {

    EditText edtNombres, edtCorreo, edtContrasena;
    Spinner spTipoUsuario;
    RadioGroup rgGenero;
    CheckBox chkTerminos;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNombres = findViewById(R.id.edtNombres);
        edtCorreo = findViewById(R.id.edtCorreo);
        edtContrasena = findViewById(R.id.edtContrasena);
        spTipoUsuario = findViewById(R.id.spTipoUsuario);
        rgGenero = findViewById(R.id.rgGenero);
        chkTerminos = findViewById(R.id.chkTerminos);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> registrarUsuario());
    }

    private void registrarUsuario() {

        String nombres = edtNombres.getText().toString().trim();
        String correo = edtCorreo.getText().toString().trim();
        String contrasena = edtContrasena.getText().toString().trim();

        if (nombres.isEmpty()) {
            edtNombres.setError("Ingrese sus nombres");
            edtNombres.requestFocus();
            return;
        }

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

        if (spTipoUsuario.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Seleccione un tipo de usuario", Toast.LENGTH_SHORT).show();
            return;
        }

        if (rgGenero.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Seleccione una opción de género", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!chkTerminos.isChecked()) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Registro completado correctamente", Toast.LENGTH_LONG).show();
    }
}