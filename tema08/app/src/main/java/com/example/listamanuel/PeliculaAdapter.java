package com.example.listamanuel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class PeliculaAdapter extends RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder> {

    private final List<Pelicula> lista;

    public PeliculaAdapter(List<Pelicula> lista) {
        this.lista = lista;
    }

    public static class PeliculaViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvTitulo;
        TextView tvAnio;

        public PeliculaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImagen = itemView.findViewById(R.id.ivImagen);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvAnio = itemView.findViewById(R.id.tvAnio);
        }
    }

    @NonNull
    @Override
    public PeliculaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pelicula, parent, false);
        return new PeliculaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PeliculaViewHolder holder, int position) {
        Pelicula pelicula = lista.get(position);
        holder.tvTitulo.setText(pelicula.getTitulo());
        holder.tvAnio.setText(pelicula.getAnio());
        Glide.with(holder.itemView)
                .load(pelicula.getImagen())
                .into(holder.ivImagen);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}