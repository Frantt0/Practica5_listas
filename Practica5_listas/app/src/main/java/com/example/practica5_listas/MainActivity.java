package com.example.practica5_listas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerJuegos;
    AdaptadorJava adaptador;
    List<Juegos> listaJuegos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerJuegos = findViewById(R.id.recyclerView);
        recyclerJuegos.setLayoutManager(new LinearLayoutManager(this));

        listaJuegos = new ArrayList<>();


        listaJuegos.add(new Juegos("Minecraft", "Juego de construcción y aventura", R.drawable.minecraft));
        listaJuegos.add(new Juegos("FIFA 18", "Simulador de fútbol", R.drawable.fifa));
        listaJuegos.add(new Juegos("Call of Duty", "Acción y disparos", R.drawable.cod));
        listaJuegos.add(new Juegos("Zelda", "Aventura épica", R.drawable.zelda));


        adaptador = new AdaptadorJava(listaJuegos);
        recyclerJuegos.setAdapter(adaptador);
    }
}