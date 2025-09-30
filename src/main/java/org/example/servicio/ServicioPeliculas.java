package org.example.servicio;

import org.example.dominio.Pelicula;

import java.util.ArrayList;
import java.util.List;

public class ServicioPeliculas implements IServicioPeliculas{

    private final List<Pelicula> peliculas;


    public ServicioPeliculas() {
        this.peliculas = new ArrayList<>();
    }

    @Override
    public void listarPeliculas() {
        System.out.println("Listado de películas:");
        peliculas.forEach(System.out::println);

    }

    @Override
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
        System.out.println("Película agregada: " + pelicula);
    }

    @Override
    public void buscarPelicula(Pelicula pelicula) {
        var index = peliculas.indexOf(pelicula);
        if (index != -1) {
            System.out.println("Película encontrada: " + peliculas.get(index));
        } else {
            System.out.println("La película no se encuentra en el catálogo.");
        }
    }

    @Override
    public void iniciarArchivo() {
    }

    public static void main(String[] args) {

        Pelicula pelicula1 = new Pelicula("Inception", "Christopher Nolan", 148);
        Pelicula pelicula2 = new Pelicula("The Matrix", "The Wachowskis", 136);
        Pelicula pelicula3 = new Pelicula("Interstellar", "Christopher Nolan", 169);

        IServicioPeliculas servicioPeliculas = new ServicioPeliculas();

        servicioPeliculas.agregarPelicula(pelicula1);
        servicioPeliculas.agregarPelicula(pelicula2);
        servicioPeliculas.agregarPelicula(pelicula3);

        servicioPeliculas.listarPeliculas();

        Pelicula peliculaBuscada = new Pelicula("Inception", "Christopher Nolan", 148);
        servicioPeliculas.buscarPelicula(peliculaBuscada);

        Pelicula peliculaNoExistente = new Pelicula("Avatar", "James Cameron", 162);
        servicioPeliculas.buscarPelicula(peliculaNoExistente);
    }
}
