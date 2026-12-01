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
import java.util.Calendar;

public class LugarAdapter extends RecyclerView.Adapter<LugarAdapter.LugarViewHolder> {

    Context context;
    ArrayList<Lugar> lista;
    ArrayList<Lugar> listaCompleta;
    String textoActual = "";
    String categoriaActual = "Todas";
    boolean soloAbiertos = false;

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
        if (lugar.getHoraApertura() == 0 && lugar.getHoraCierre() == 24) {
            holder.tvHorario.setText("Horario: abierto las 24 horas");
        } else {
            holder.tvHorario.setText("Horario: " + lugar.getHoraApertura() + ":00 - " + lugar.getHoraCierre() + ":00");
        }

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, DetalleLugarActivity.class);

            intent.putExtra("nombre", lugar.getNombre());
            intent.putExtra("categoria", lugar.getCategoria());
            intent.putExtra("ubicacion", lugar.getUbicacion());
            intent.putExtra("descripcion", lugar.getDescripcion());
            intent.putExtra("imagen", lugar.getImagen());
            intent.putExtra("horaApertura", lugar.getHoraApertura());
            intent.putExtra("horaCierre", lugar.getHoraCierre());
            intent.putExtra("id", lugar.getId());
            intent.putExtra("nombre", lugar.getNombre());

            context.startActivity(intent);
        });
    }

    public void cargarLugares(ArrayList<Lugar> nuevos) {
        listaCompleta.clear();
        listaCompleta.addAll(nuevos);
        aplicarFiltros();
    }

    public void filtrarPorTexto(String texto) {
        textoActual = texto;
        aplicarFiltros();
    }

    public void filtrarPorCategoria(String categoria) {
        categoriaActual = categoria;
        aplicarFiltros();
    }

    public void filtrarSoloAbiertos(boolean activado) {
        soloAbiertos = activado;
        aplicarFiltros();
    }

    private void aplicarFiltros() {
        lista.clear();
        String buscado = textoActual.toLowerCase().trim();
        int horaActual = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);

        for (Lugar l : listaCompleta) {
            boolean coincideNombre = l.getNombre().toLowerCase().contains(buscado);
            boolean coincideCategoria = categoriaActual.equals("Todas")
                    || l.getCategoria().equals(categoriaActual);
            boolean estaAbierto = !soloAbiertos
                    || (horaActual >= l.getHoraApertura() && horaActual < l.getHoraCierre());
            if (coincideNombre && coincideCategoria && estaAbierto) {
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

        TextView tvNombre, tvCategoria, tvUbicacion, tvHorario;
        ImageView imgLugar;

        public LugarViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNombre = itemView.findViewById(R.id.tvNombreLugar);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvUbicacion = itemView.findViewById(R.id.tvUbicacion);
            tvHorario = itemView.findViewById(R.id.tvHorario);
            imgLugar = itemView.findViewById(R.id.imgLugar);
        }
    }
}