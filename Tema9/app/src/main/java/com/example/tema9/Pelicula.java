package com.example.tema9;

public class Pelicula {
    private int id;
    private String titulo;
    private String anio;
    private String imagen;

    public Pelicula(int id, String titulo, String anio, String imagen) {
        this.id = id;
        this.titulo = titulo;
        this.anio = anio;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAnio() {
        return anio;
    }

    public String getImagen() {
        return imagen;
    }
}