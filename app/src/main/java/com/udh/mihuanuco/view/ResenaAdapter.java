package com.udh.mihuanuco.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.mihuanuco.R;
import com.udh.mihuanuco.model.Resena;

import java.util.ArrayList;

public class ResenaAdapter extends RecyclerView.Adapter<ResenaAdapter.ResenaViewHolder> {

    Context context;
    ArrayList<Resena> lista;

    public interface AlTocar {
        void alTocar(Resena resena);
    }

    AlTocar oyente;

    public void setOyente(AlTocar oyente) {
        this.oyente = oyente;
    }

    public ResenaAdapter(Context context, ArrayList<Resena> lista) {
        this.context = context;
        this.lista = lista;
    }

    @NonNull
    @Override
    public ResenaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(context).inflate(R.layout.item_resena, parent, false);
        return new ResenaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ResenaViewHolder holder, int position) {
        Resena resena = lista.get(position);

        holder.tvAutor.setText(resena.getAutor());
        holder.rbResena.setRating(resena.getCalificacion());
        holder.tvComentario.setText(resena.getComentario());
        holder.itemView.setOnClickListener(v -> {
            if (oyente != null) oyente.alTocar(resena);
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public void actualizar(ArrayList<Resena> nuevas) {
        lista.clear();
        lista.addAll(nuevas);
        notifyDataSetChanged();
    }

    public static class ResenaViewHolder extends RecyclerView.ViewHolder {

        TextView tvAutor, tvComentario;
        RatingBar rbResena;

        public ResenaViewHolder(@NonNull View itemView) {
            super(itemView);

            tvAutor = itemView.findViewById(R.id.tvResenaAutor);
            rbResena = itemView.findViewById(R.id.rbResena);
            tvComentario = itemView.findViewById(R.id.tvResenaComentario);
        }
    }
}