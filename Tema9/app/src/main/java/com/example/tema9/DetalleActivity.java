package com.example.tema9;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "extra_id";

    private ImageView ivImagen;
    private TextView tvTitulo, tvAnio, tvMensaje;
    private RequestQueue cola;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        MaterialToolbar toolbar = findViewById(R.id.toolbarDetalle);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivImagen = findViewById(R.id.ivDetalleImagen);
        tvTitulo = findViewById(R.id.tvDetalleTitulo);
        tvAnio = findViewById(R.id.tvDetalleAnio);
        tvMensaje = findViewById(R.id.tvDetalleMensaje);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        if (id == -1) {
            mostrarMensaje("No se ha recibido ningun identificador.");
            return;
        }

        String url = Uri.parse("http://10.0.2.2/api/ver.php").buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build()
                .toString();

        cola = Volley.newRequestQueue(this);
        cargarDetalle(url);
    }

    private void cargarDetalle(String url) {
        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                respuesta -> {
                    try {
                        String titulo = respuesta.getString("titulo");
                        String anio = respuesta.getString("anio");
                        String imagen = respuesta.getString("imagen");

                        tvMensaje.setVisibility(View.GONE);
                        tvTitulo.setText(titulo);
                        tvAnio.setText(anio);

                        if (getSupportActionBar() != null) {
                            getSupportActionBar().setTitle(titulo);
                        }

                        Glide.with(this)
                                .load(imagen)
                                .into(ivImagen);
                    } catch (JSONException e) {
                        Log.e("API_DETALLE", "Error al parsear JSON", e);
                        mostrarMensaje("Error al leer los datos del elemento.");
                    }
                },
                error -> {
                    Log.e("API_DETALLE", "Error en ver.php", error);
                    if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
                        mostrarMensaje("Esta película ya no está en el servidor.");
                    } else {
                        mostrarMensaje("No se ha podido conectar con el servidor.");
                    }
                }
        );

        cola.add(peticion);
    }

    private void mostrarMensaje(String texto) {
        tvMensaje.setVisibility(View.VISIBLE);
        tvMensaje.setText(texto);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}