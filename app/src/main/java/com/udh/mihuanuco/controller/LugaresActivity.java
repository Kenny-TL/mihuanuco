package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.api.LugarApi;
import com.udh.mihuanuco.api.SupabaseClient;
import com.udh.mihuanuco.model.Lugar;
//import com.udh.mihuanuco.model.LugarData;
import com.udh.mihuanuco.view.LugarAdapter;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LugaresActivity extends AppCompatActivity {

    RecyclerView rvLugares;
    LugarAdapter adapter;
    EditText etBuscar;
    Spinner spCategoria;
    CheckBox cbSoloAbiertos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lugar_turistico);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvLugares = findViewById(R.id.rvLugares);
        etBuscar = findViewById(R.id.etBuscar);
        spCategoria = findViewById(R.id.spCategoria);
        cbSoloAbiertos = findViewById(R.id.cbSoloAbiertos);

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filtrarPorTexto(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        spCategoria.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String categoria = parent.getItemAtPosition(position).toString();
                adapter.filtrarPorCategoria(categoria);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        cbSoloAbiertos.setOnCheckedChangeListener((buttonView, isChecked) -> {
            adapter.filtrarSoloAbiertos(isChecked);
        });

        rvLugares.setLayoutManager(new LinearLayoutManager(this));

        adapter = new LugarAdapter(this, new ArrayList<>());

        rvLugares.setAdapter(adapter);

        cargarLugares();
    }

    private void cargarLugares() {
        SupabaseClient.obtener().obtenerLugares().enqueue(new Callback<List<LugarApi>>() {
            @Override
            public void onResponse(Call<List<LugarApi>> call, Response<List<LugarApi>> respuesta) {
                if (respuesta.isSuccessful() && respuesta.body() != null) {
                    ArrayList<Lugar> lugares = new ArrayList<>();
                    for (LugarApi api : respuesta.body()) {
                        lugares.add(api.aLugar(LugaresActivity.this));
                    }
                    adapter.cargarLugares(lugares);
                } else {
                    Toast.makeText(LugaresActivity.this,
                            "Error del servidor: " + respuesta.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<LugarApi>> call, Throwable t) {
                Toast.makeText(LugaresActivity.this,
                        "No se pudo conectar. Revisa tu internet.", Toast.LENGTH_LONG).show();
            }
        });
    }
}