package com.udh.mihuanuco.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.api.SupabaseClient;
import com.udh.mihuanuco.logic.PropuestaRules;
import com.udh.mihuanuco.model.Propuesta;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MisPropuestasActivity extends AppCompatActivity {

    ListView lvPropuestas;
    TextView tvEstado;
    final ArrayList<Propuesta> propuestas = new ArrayList<>();
    final ArrayList<String> textos = new ArrayList<>();
    ArrayAdapter<String> adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_propuestas);

        lvPropuestas = findViewById(R.id.lvPropuestas);
        tvEstado = findViewById(R.id.tvEstadoPropuestas);

        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, textos);
        lvPropuestas.setAdapter(adaptador);
        lvPropuestas.setOnItemClickListener((parent, view, position, id) ->
                mostrarOpciones(propuestas.get(position)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarPropuestas();
    }

    private void cargarPropuestas() {
        tvEstado.setText("Cargando propuestas...");

        SupabaseClient.obtener().obtenerPropuestas().enqueue(new Callback<List<Propuesta>>() {
            @Override
            public void onResponse(Call<List<Propuesta>> call, Response<List<Propuesta>> r) {
                if (r.isSuccessful() && r.body() != null) {
                    propuestas.clear();
                    textos.clear();
                    for (Propuesta p : r.body()) {
                        propuestas.add(p);
                        textos.add(p.nombre + "  —  " + p.estado + "\n"
                                + p.categoria + " · " + p.ubicacion);
                    }
                    adaptador.notifyDataSetChanged();

                    if (propuestas.isEmpty()) {
                        tvEstado.setText("Aún no hay propuestas");
                    } else {
                        tvEstado.setText(propuestas.size() + " propuestas. Toca una para editar o eliminar.");
                    }
                } else {
                    tvEstado.setText("Error del servidor: " + r.code());
                }
            }

            @Override
            public void onFailure(Call<List<Propuesta>> call, Throwable t) {
                tvEstado.setText("Sin conexión: no se pudieron cargar las propuestas");
            }
        });
    }

    private void mostrarOpciones(Propuesta p) {
        if (!PropuestaRules.puedeModificar(p.estado)) {
            new AlertDialog.Builder(this)
                    .setTitle(p.nombre)
                    .setMessage("Esta propuesta está " + p.estado.toLowerCase()
                            + " y ya no se puede modificar.")
                    .setPositiveButton("Entendido", null)
                    .show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle(p.nombre)
                .setItems(new String[]{"Editar", "Eliminar"}, (dialogo, opcion) -> {
                    if (opcion == 0) {
                        editar(p);
                    } else {
                        confirmarEliminar(p);
                    }
                })
                .show();
    }

    private void editar(Propuesta p) {
        Intent i = new Intent(this, ProponerLugarActivity.class);
        i.putExtra("id", p.id.longValue());
        i.putExtra("nombre", p.nombre);
        i.putExtra("ubicacion", p.ubicacion);
        i.putExtra("descripcion", p.descripcion);
        i.putExtra("categoria", p.categoria);
        i.putExtra("acceso", p.acceso);
        i.putExtra("tiene_fotos", p.tieneFotos);
        startActivity(i);
    }

    private void confirmarEliminar(Propuesta p) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar propuesta")
                .setMessage("¿Seguro que deseas eliminar \"" + p.nombre + "\"?")
                .setPositiveButton("Eliminar", (d, w) -> eliminar(p))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void eliminar(Propuesta p) {
        SupabaseClient.obtener().eliminarPropuesta("eq." + p.id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> r) {
                if (r.isSuccessful()) {
                    Toast.makeText(MisPropuestasActivity.this,
                            "Propuesta eliminada", Toast.LENGTH_SHORT).show();
                    cargarPropuestas();
                } else {
                    Toast.makeText(MisPropuestasActivity.this,
                            "Error del servidor: " + r.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(MisPropuestasActivity.this,
                        "Sin conexión: no se pudo eliminar", Toast.LENGTH_LONG).show();
            }
        });
    }
}