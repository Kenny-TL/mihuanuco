package com.udh.mihuanuco.controller;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.udh.mihuanuco.BuildConfig;
import com.udh.mihuanuco.R;
import com.udh.mihuanuco.api.SupabaseClient;
import com.udh.mihuanuco.logic.PropuestaRules;
import com.udh.mihuanuco.model.Propuesta;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProponerLugarActivity extends AppCompatActivity {

    EditText edtNombreLugar, edtUbicacion, edtDescripcion;
    Spinner spCategoria;
    RadioGroup rgAcceso;
    CheckBox chkConfirmacion;
    Switch swFotografias;
    Button btnEnviarPropuesta, btnVerPropuestas, btnElegirFoto;
    ImageView imgVistaPrevia;

    Uri fotoUri;
    ActivityResultLauncher<PickVisualMediaRequest> selectorFoto =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    fotoUri = uri;
                    Glide.with(this).load(uri).into(imgVistaPrevia);
                    imgVistaPrevia.setVisibility(View.VISIBLE);
                }
            });
    long idEdicion = -1;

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
        btnVerPropuestas = findViewById(R.id.btnVerPropuestas);
        btnElegirFoto = findViewById(R.id.btnElegirFoto);
        imgVistaPrevia = findViewById(R.id.imgVistaPrevia);

        btnEnviarPropuesta.setOnClickListener(v -> enviarPropuesta());
        btnVerPropuestas.setOnClickListener(v ->
                startActivity(new Intent(this, MisPropuestasActivity.class)));

        idEdicion = getIntent().getLongExtra("id", -1);
        if (idEdicion != -1) {
            cargarDatosParaEditar();
        }

        swFotografias.setOnCheckedChangeListener((boton, activado) ->
                btnElegirFoto.setVisibility(activado ? View.VISIBLE : View.GONE));

        btnElegirFoto.setOnClickListener(v -> selectorFoto.launch(
                new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                        .build()));
    }

    private void cargarDatosParaEditar() {
        Intent i = getIntent();
        edtNombreLugar.setText(i.getStringExtra("nombre"));
        edtUbicacion.setText(i.getStringExtra("ubicacion"));
        edtDescripcion.setText(i.getStringExtra("descripcion"));
        swFotografias.setChecked(i.getBooleanExtra("tiene_fotos", false));

        String categoria = i.getStringExtra("categoria");
        for (int p = 0; p < spCategoria.getCount(); p++) {
            if (spCategoria.getItemAtPosition(p).toString().equals(categoria)) {
                spCategoria.setSelection(p);
            }
        }

        if ("Libre".equals(i.getStringExtra("acceso"))) {
            rgAcceso.check(R.id.rbLibre);
        } else {
            rgAcceso.check(R.id.rbPagado);
        }

        btnEnviarPropuesta.setText("Guardar cambios");
        btnVerPropuestas.setVisibility(View.GONE);
    }


    private void subirFoto(Uri uri, java.util.function.Consumer<String> alTerminar) {
        btnEnviarPropuesta.setEnabled(false);

        new Thread(() -> {
            try {
                String tipo = getContentResolver().getType(uri);
                if (tipo == null) tipo = "image/jpeg";

                ByteArrayOutputStream salida = new ByteArrayOutputStream();
                try (InputStream in = getContentResolver().openInputStream(uri)) {
                    byte[] buffer = new byte[8192];
                    int leidos;
                    while ((leidos = in.read(buffer)) != -1) {
                        salida.write(buffer, 0, leidos);
                    }
                }
                byte[] bytes = salida.toByteArray();

                if (bytes.length > 5 * 1024 * 1024) {
                    runOnUiThread(() -> {
                        btnEnviarPropuesta.setEnabled(true);
                        Toast.makeText(this, "La foto supera los 5 MB", Toast.LENGTH_LONG).show();
                    });
                    return;
                }

                String extension = MimeTypeMap.getSingleton().getExtensionFromMimeType(tipo);
                String archivo = System.currentTimeMillis() + "." + extension;
                String base = BuildConfig.SUPABASE_URL.replaceAll("/+$", "") + "/storage/v1/object/";

                RequestBody cuerpo = RequestBody.create(MediaType.parse(tipo), bytes);
                Response<Void> r = SupabaseClient.obtener()
                        .subirFoto(base + "fotos/" + archivo, cuerpo).execute();

                if (r.isSuccessful()) {
                    String urlPublica = base + "public/fotos/" + archivo;
                    runOnUiThread(() -> alTerminar.accept(urlPublica));
                } else {
                    runOnUiThread(() -> {
                        btnEnviarPropuesta.setEnabled(true);
                        Toast.makeText(this, "No se pudo subir la foto: " + r.code(),
                                Toast.LENGTH_LONG).show();
                    });
                }
            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnEnviarPropuesta.setEnabled(true);
                    Toast.makeText(this, "Error al subir la foto", Toast.LENGTH_LONG).show();
                });
            }
        }).start();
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

        String error = PropuestaRules.validar(nombre, descripcion);
        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_LONG).show();
            return;
        }

        if (swFotografias.isChecked() && fotoUri == null && idEdicion == -1) {
            Toast.makeText(this, "Elige una foto o apaga la opción de fotografías", Toast.LENGTH_SHORT).show();
            return;
        }


        Propuesta propuesta = new Propuesta();
        propuesta.nombre = nombre;
        propuesta.ubicacion = ubicacion;
        propuesta.descripcion = descripcion;
        propuesta.categoria = spCategoria.getSelectedItem().toString();
        propuesta.acceso = (rgAcceso.getCheckedRadioButtonId() == R.id.rbLibre) ? "Libre" : "Pagado";
        propuesta.tieneFotos = swFotografias.isChecked();

        if (swFotografias.isChecked() && fotoUri != null) {
            subirFoto(fotoUri, url -> {
                propuesta.fotoUrl = url;
                guardarPropuesta(propuesta);
            });
        } else {
            guardarPropuesta(propuesta);
        }
    }

    private void guardarPropuesta(Propuesta propuesta) {
        btnEnviarPropuesta.setEnabled(false);

        Callback<Void> respuesta = new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> r) {
                btnEnviarPropuesta.setEnabled(true);
                if (r.isSuccessful()) {
                    if (idEdicion == -1) {
                        Toast.makeText(ProponerLugarActivity.this,
                                "Propuesta guardada correctamente", Toast.LENGTH_LONG).show();
                        limpiarFormulario();
                    } else {
                        Toast.makeText(ProponerLugarActivity.this,
                                "Cambios guardados", Toast.LENGTH_LONG).show();
                        finish();
                    }
                } else {
                    Toast.makeText(ProponerLugarActivity.this,
                            "Error del servidor: " + r.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                btnEnviarPropuesta.setEnabled(true);
                Toast.makeText(ProponerLugarActivity.this,
                        "Sin conexión: no se pudo enviar la propuesta", Toast.LENGTH_LONG).show();
            }
        };

        if (idEdicion == -1) {
            SupabaseClient.obtener().crearPropuesta(propuesta).enqueue(respuesta);
        } else {
            SupabaseClient.obtener().editarPropuesta("eq." + idEdicion, propuesta).enqueue(respuesta);
        }
    }
    private void limpiarFormulario() {
        edtNombreLugar.setText("");
        edtUbicacion.setText("");
        edtDescripcion.setText("");
        spCategoria.setSelection(0);
        rgAcceso.clearCheck();
        chkConfirmacion.setChecked(false);
        swFotografias.setChecked(false);
        fotoUri = null;
        imgVistaPrevia.setVisibility(View.GONE);
    }
}