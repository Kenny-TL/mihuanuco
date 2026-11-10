package com.udh.mihuanuco.view;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.controller.DetalleLugarActivity;
import com.udh.mihuanuco.model.Lugar;

import java.util.ArrayList;

public class LugarAdapter extends RecyclerView.Adapter<LugarAdapter.LugarViewHolder> {

    Context context;
    ArrayList<Lugar> lista;

    public LugarAdapter(Context context, ArrayList<Lugar> lista) {
        this.context = context;
        this.lista = lista;
    }

    @NonNull
    @Override
    public LugarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View vista = LayoutInflater.from(context).inflate(R.layout.item_lugar, parent, false);

        return new LugarViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull LugarViewHolder holder, int position) {

        Lugar lugar = lista.get(position);

        holder.txtNombre.setText(lugar.getNombre());
        holder.txtCategoria.setText("Categoría: " + lugar.getCategoria());
        holder.txtUbicacion.setText("Ubicación: " + lugar.getUbicacion());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, DetalleLugarActivity.class);

            intent.putExtra("nombre", lugar.getNombre());
            intent.putExtra("categoria", lugar.getCategoria());
            intent.putExtra("ubicacion", lugar.getUbicacion());
            intent.putExtra("descripcion", lugar.getDescripcion());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class LugarViewHolder extends RecyclerView.ViewHolder {

        TextView txtNombre, txtCategoria, txtUbicacion;

        public LugarViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNombre = itemView.findViewById(R.id.txtNombreLugar);
            txtCategoria = itemView.findViewById(R.id.txtCategoria);
            txtUbicacion = itemView.findViewById(R.id.txtUbicacion);
        }
    }
}