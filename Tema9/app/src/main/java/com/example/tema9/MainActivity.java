package com.example.tema9;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";

    private RecyclerView rvPeliculas;
    private PeliculaAdapter adaptador;
    private final List<Pelicula> peliculas = new ArrayList<>();
    private RequestQueue cola;
    private CircularProgressIndicator progressCarga;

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

        rvPeliculas = findViewById(R.id.rvPeliculas);
        rvPeliculas.setLayoutManager(new LinearLayoutManager(this));
        adaptador = new PeliculaAdapter(peliculas);
        rvPeliculas.setAdapter(adaptador);

        progressCarga = findViewById(R.id.progressCarga);
        cola = Volley.newRequestQueue(this);
        cargarPeliculas();
    }

    private void cargarPeliculas() {
        progressCarga.setVisibility(View.VISIBLE);

        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET,
                URL_LISTAR,
                null,
                respuesta -> {
                    progressCarga.setVisibility(View.GONE);
                    rellenarLista(respuesta);
                },
                error -> {
                    progressCarga.setVisibility(View.GONE);
                    Log.e("API_LISTAR", "Error al conectar con el servidor", error);
                    Toast.makeText(this, "No se ha podido conectar con el servidor", Toast.LENGTH_SHORT).show();
                }
        );

        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {
        peliculas.clear();
        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                int id = obj.getInt("id");
                String titulo = obj.getString("titulo");
                String anio = obj.getString("anio");
                String imagen = obj.getString("imagen");
                peliculas.add(new Pelicula(id, titulo, anio, imagen));
            }
        } catch (JSONException e) {
            Log.e("API_LISTAR", "Error al parsear el JSON", e);
            Toast.makeText(this, "Error al leer los datos del servidor", Toast.LENGTH_SHORT).show();
        }
        adaptador.notifyDataSetChanged();
    }
}