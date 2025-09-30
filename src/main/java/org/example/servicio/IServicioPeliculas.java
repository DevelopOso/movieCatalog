package org.example.servicio;

import org.example.dominio.Pelicula;

public interface IServicioPeliculas {
    void listarPeliculas();
    void agregarPelicula(Pelicula pelicula);
    void buscarPelicula(Pelicula pelicula);
    void iniciarArchivo();
}
