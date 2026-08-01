package org.example;

import java.util.ArrayList;

public class MovieManager<T> {
    private ArrayList<Movie> movies = new ArrayList<>();

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void removeMovie(String id) {
        for (Movie movie : movies) {
            if (movie.getId().equals(id)) {
                movies.remove(movie);
                break;
            }
        }
    }

    public Movie getMovie(String id) {
        for (Movie movie : movies) {
            if (movie.getId().equals(id)) {
                return movie;
            }
        }
        return null;
    }

    public Movie getMovieByName(String name) {
        for (Movie movie : movies) {
            if (movie.getTitle().equals(name)) {
                return movie;
            }
        }
        return null;
    }

    public ArrayList<Movie> getMovieByRating(double rating) {
        ArrayList<Movie> result = new ArrayList<Movie>();
        for (Movie movie : movies) {
            if (movie.getRating() > rating) {
                result.add(movie);
            }
        }
        return result;
    }

    public void updateMovie(String id, Movie newMovie) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId().equals(id)) {
                movies.set(i, newMovie);
                break;
            }
        }
    }

    public void printAllMovies() {
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

}
