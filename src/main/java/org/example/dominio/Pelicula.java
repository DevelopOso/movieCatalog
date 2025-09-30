package org.example.dominio;

import java.util.Objects;

public class Pelicula {
    private String movieName;
    private String director;
    private int duration; // Duración en minutos

    public Pelicula(){}

    public Pelicula(String movieName, String director, int duration) {
        this.movieName = movieName;
        this.director = director;
        this.duration = duration;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getDirector() {
        return director;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + movieName + '\'' +
                ", director='" + director + '\'' +
                ", duracion=" + duration +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Pelicula pelicula = (Pelicula) o;
        return duration == pelicula.duration && Objects.equals(movieName, pelicula.movieName) && Objects.equals(director, pelicula.director);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(movieName);
        result = 31 * result + Objects.hashCode(director);
        result = 31 * result + duration;
        return result;
    }
}
