package org.example.servicio;

import org.example.dominio.Pelicula;

import java.io.*;

public class ServicioPeliculasArchivo implements IServicioPeliculas{

    private final String fileName = "src/main/resources/peliculas.txt";

    public ServicioPeliculasArchivo() {
        try {
            var file = new File(fileName);
            if (file.exists()) {
                System.out.println("El archivo ya existe.");
            } else {
                var salida = new PrintWriter(new FileWriter(file));
                salida.close();
                System.out.println("Archivo creado: " + file.getName());
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al crear el archivo.");
        }
        iniciarArchivo();
    }
    @Override
    public void listarPeliculas() {
        try {
            var file = new File(fileName);
            if (file.exists()) {
                var entrada = new BufferedReader( new FileReader(file));
                System.out.println("Listado de películas:");
                var linea = entrada.readLine();
                while (linea != null) {
                    var partes = linea.split(";");
                    if (partes.length == 3) {
                        String nombre = partes[0];
                        String director = partes[1];
                        int duracion = Integer.parseInt(partes[2]);
                        var pelicula = new Pelicula(nombre, director, duracion);
                        System.out.println(pelicula);
                        linea = entrada.readLine();
                    } else {
                        System.out.println("Formato incorrecto en la línea: " + linea);
                    }
                }
                entrada.close();
            } else {
                System.out.println("El archivo no existe.");
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo.");
        }
    }

    @Override
    public void agregarPelicula(Pelicula pelicula) {
        try {
            var salida = new PrintWriter(new FileWriter(fileName, true));
            salida.println(pelicula.getMovieName() + ";" + pelicula.getDirector() + ";" + pelicula.getDuration());
            salida.close();
            System.out.println("Película agregada: " + pelicula);
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo.");
        }
    }

    @Override
    public void buscarPelicula(Pelicula pelicula) {
        try {
            var file = new File(fileName);
            if (file.exists()) {
                var entrada = new BufferedReader(new FileReader(file));
                var linea = entrada.readLine();
                var encontrada = false;
                while (linea != null) {
                    var partes = linea.split(";");
                    if (partes.length == 3) {
                        String nombre = partes[0];
                        String director = partes[1];
                        int duracion = Integer.parseInt(partes[2]);
                        var peliculaArchivo = new Pelicula(nombre, director, duracion);
                        if (peliculaArchivo.equals(pelicula)) {
                            System.out.println("Película encontrada: " + peliculaArchivo);
                            encontrada = true;
                            break;
                        }
                    }
                    linea = entrada.readLine();
                }
                if (!encontrada) {
                    System.out.println("La película no se encuentra en el catálogo.");
                }
                entrada.close();
            } else {
                System.out.println("El archivo no existe.");
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo.");
        }
    }

    @Override
    public void iniciarArchivo() {

    }
}
