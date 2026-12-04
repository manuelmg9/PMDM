package com.example.listamanuel;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private final ArrayList<Pelicula> lista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        lista.add(new Pelicula("Titanic", "1997", "https://picsum.photos/id/1011/300/300"));
        lista.add(new Pelicula("Avatar", "2009", "https://picsum.photos/id/1015/300/300"));
        lista.add(new Pelicula("Coco", "2017", "https://picsum.photos/id/1018/300/300"));

        RecyclerView rv = findViewById(R.id.rvPeliculas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new PeliculaAdapter(lista));
    }
}