package org.example.presentacion;

import org.example.servicio.IServicioPeliculas;
import org.example.servicio.ServicioPeliculas;
import org.example.servicio.ServicioPeliculasArchivo;

import java.util.Scanner;

public class CatalogoPeliculasApp {
    public static void main(String[] args) {
       var salir = false;
       var consola = new Scanner(System.in);

        IServicioPeliculas servicioPeliculas = new ServicioPeliculasArchivo();

        while (!salir) {
            try {
                mostrarMenu();
                salir = ejecutarOpcion(consola, servicioPeliculas);
            } catch (Exception e) {
                System.out.println("Ocurrió un error: " + e.getMessage());
            }
        }

    }

    private static void mostrarMenu() {
        System.out.println("""
                ====== Catálogo de Películas ======
                1. Listar películas
                2. Agregar película
                3. Buscar película
                4. Salir
                ===================================
                Elige una opción (1-4):""");
    }

    private static boolean ejecutarOpcion(Scanner consola, IServicioPeliculas servicioPeliculas) {
        var opcion = consola.nextLine();
        switch (opcion) {
            case "1" -> servicioPeliculas.listarPeliculas();
            case "2" -> {
                System.out.println("Ingrese el nombre de la película:");
                var nombre = consola.nextLine();
                System.out.println("Ingrese el director de la película:");
                var director = consola.nextLine();
                System.out.println("Ingrese la duración de la película (en minutos):");
                var duracion = Integer.parseInt(consola.nextLine());
                var pelicula = new org.example.dominio.Pelicula(nombre, director, duracion);
                servicioPeliculas.agregarPelicula(pelicula);
            }
            case "3" -> {
                System.out.println("Ingrese el nombre de la película a buscar:");
                var nombre = consola.nextLine();
                System.out.println("Ingrese el director de la película a buscar:");
                var director = consola.nextLine();
                System.out.println("Ingrese la duración de la película a buscar (en minutos):");
                var duracion = Integer.parseInt(consola.nextLine());
                var pelicula = new org.example.dominio.Pelicula(nombre, director, duracion);
                servicioPeliculas.buscarPelicula(pelicula);
            }
            case "4" -> {
                System.out.println("Saliendo del programa...");
                return true;
            }
            default -> System.out.println("Opción no válida. Por favor, elige una opción entre 1 y 4.");
        }
        return false;
    }
}