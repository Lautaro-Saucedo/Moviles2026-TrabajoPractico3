package com.example.trabajopractico.Libro;

public class Libro {
    private String titulo,autor,descripcion;
    private int tapa,anio,paginas;

    public Libro(String titulo, String autor, int anio, String descripcion, int paginas,int tapa) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.descripcion = descripcion;
        this.paginas = paginas;
        this.tapa=tapa;
    }

    public int getTapa() {
        return tapa;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPaginas() {
        return paginas;
    }
}
