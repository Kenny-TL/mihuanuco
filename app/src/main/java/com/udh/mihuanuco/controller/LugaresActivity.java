package com.udh.mihuanuco.controller;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.model.LugarData;
import com.udh.mihuanuco.view.LugarAdapter;

public class LugaresActivity extends AppCompatActivity {

    RecyclerView rvLugares;
    LugarAdapter adapter;
    EditText etBuscar;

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

        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filtrar(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        rvLugares.setLayoutManager(new LinearLayoutManager(this));

        adapter = new LugarAdapter(this, LugarData.obtenerLugares());

        rvLugares.setAdapter(adapter);
    }
}