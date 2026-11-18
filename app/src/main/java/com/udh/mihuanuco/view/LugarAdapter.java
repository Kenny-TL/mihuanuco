package com.udh.mihuanuco.view;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
    ArrayList<Lugar> listaCompleta;
    String textoActual = "";
    String categoriaActual = "Todas";

    public LugarAdapter(Context context, ArrayList<Lugar> lista) {
        this.context = context;
        this.lista = lista;
        this.listaCompleta = new ArrayList<>(lista);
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

        holder.tvNombre.setText(lugar.getNombre());
        holder.tvCategoria.setText("Categoría: " + lugar.getCategoria());
        holder.tvUbicacion.setText("Ubicación: " + lugar.getUbicacion());
        holder.imgLugar.setImageResource(lugar.getImagen());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, DetalleLugarActivity.class);

            intent.putExtra("nombre", lugar.getNombre());
            intent.putExtra("categoria", lugar.getCategoria());
            intent.putExtra("ubicacion", lugar.getUbicacion());
            intent.putExtra("descripcion", lugar.getDescripcion());
            intent.putExtra("imagen", lugar.getImagen());


            context.startActivity(intent);
        });
    }

    public void filtrarPorTexto(String texto) {
        textoActual = texto;
        aplicarFiltros();
    }

    public void filtrarPorCategoria(String categoria) {
        categoriaActual = categoria;
        aplicarFiltros();
    }

    private void aplicarFiltros() {
        lista.clear();
        String buscado = textoActual.toLowerCase().trim();

        for (Lugar l : listaCompleta) {
            boolean coincideNombre = l.getNombre().toLowerCase().contains(buscado);
            boolean coincideCategoria = categoriaActual.equals("Todas")
                    || l.getCategoria().equals(categoriaActual);

            if (coincideNombre && coincideCategoria) {
                lista.add(l);
            }
        }

        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class LugarViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre, tvCategoria, tvUbicacion;
        ImageView imgLugar;

        public LugarViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNombre = itemView.findViewById(R.id.tvNombreLugar);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvUbicacion = itemView.findViewById(R.id.tvUbicacion);
            imgLugar = itemView.findViewById(R.id.imgLugar);
        }
    }
}