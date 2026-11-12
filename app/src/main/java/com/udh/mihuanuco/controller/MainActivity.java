package com.udh.mihuanuco.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.udh.mihuanuco.R;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_lugares) {
            Intent intent = new Intent(MainActivity.this, LugaresActivity.class);
            startActivity(intent);
            return true;

        } else if (id == R.id.menu_registro) {
            Intent intent = new Intent(MainActivity.this, RegistroActivity.class);
            startActivity(intent);
            return true;

        } else if (id == R.id.menu_proponer) {
            Intent intent = new Intent(MainActivity.this, ProponerLugarActivity.class);
            startActivity(intent);
            return true;

        } else if (id == R.id.menu_ingresar) {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_cerrar_sesion) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}