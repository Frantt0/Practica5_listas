package com.example.practica5_listas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AdaptadorJava extends RecyclerView.Adapter<JuegosViewHolder> {

    private List<Juegos> listaJuegos;

    public AdaptadorJava(List<Juegos> listaJuegos) {
        this.listaJuegos = listaJuegos;
    }

    @NonNull
    @Override
    public JuegosViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.juegos, parent, false);
        return new JuegosViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JuegosViewHolder holder, int position) {
        Juegos juego = listaJuegos.get(position);
        holder.tvNombre.setText(juego.getNombre());
        holder.tvDescripcion.setText(juego.getDescripcion());
        holder.ivImagen.setImageResource(juego.getImagen());
    }

    @Override
    public int getItemCount() {
        return listaJuegos.size();
    }
}
