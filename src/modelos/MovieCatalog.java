package modelos;

import algoritmos.InsertionSort;
import algoritmos.MergeSort;
import algoritmos.QuickSort;
import algoritmos.RadixSort;
import algoritmos.SelectionSort;
import comparadores.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MovieCatalog {

    private ArrayList<Movie> movies;
    private String sortedByAttribute;

    public MovieCatalog(ArrayList<Movie> movies) {
        this.movies = movies;
        this.sortedByAttribute = null;
    }

    public void sortByAlgorithm(String algorithm, String attribute) {
        Comparator<Movie> comparador;

        switch (attribute.toLowerCase()) {
            case "director":
                comparador = new DirectorComparador();
                break;
            case "genre":
                comparador = new GeneroComparador();
                break;
            case "year":
                comparador = new AnnioComparador();
                break;
            case "rating":
            default:
                comparador = new RatingComparador();
                attribute = "rating";
                break;
        }

        switch (algorithm.toLowerCase()) {
            case "insertionsort":
                InsertionSort.sort(this.movies, comparador);
                break;
            case "selectionsort":
                SelectionSort.sort(this.movies, comparador);
                break;
            case "mergesort":
                MergeSort.sort(this.movies, comparador);
                break;
            case "quicksort":
                QuickSort.sort(this.movies, comparador);
                break;
            case "radixsort":
                // radixSort solo ordena por rating
                RadixSort.sortByRating(this.movies);
                
                // se fuerza a que el atributo sea rating, para luego asignar correctamente
                attribute = "rating"; 
                break;
            default:
                Collections.sort(this.movies, comparador);
                break;
        }

        // Esta línea ahora SIEMPRE asignará "rating" si se usó RadixSort
        this.sortedByAttribute = attribute;
    }

    public ArrayList<Movie> getMoviesByRating(double rating) {
    ArrayList<Movie> result = new ArrayList<>();
    double tolerance = 0.001;

    if ("rating".equals(sortedByAttribute)) {
        //busqueda binaria (solo para encontrar un punto de inicio)
        int index = Collections.binarySearch(movies, new Movie(null, null, null, 0, rating),
                new RatingComparador());
        
        int startIndex;
        if (index >= 0) {
            // si se encuentra un match exacto, empieza ahí
            startIndex = index;
        } else {
            // si NO, se calcula el punto de inserción
            // este es el indice del primer elemento MÁS GRANDE que el 'rating'
            startIndex = -(index + 1);
        }

        // se escanea a la IZQUIERDA (para ratings menores)
        // se empieza desde el índice ANTERIOR al startIndex
        for (int i = startIndex - 1; i >= 0; i--) {
            // ahora se aplica la logica de tolerancia
            if (Math.abs(movies.get(i).getRating() - rating) <= tolerance) {
                result.add(movies.get(i));
            } else {
                // si se sale de la tolerancia, break (la lista esta ordenada)
                break; 
            }
        }

        // escanea a la derecha (ratings mayores)
        // se empieza desde startIndex (podría estar en tolerancia)
        for (int i = startIndex; i < movies.size(); i++) {
            //lógica de tolerancia
            if (Math.abs(movies.get(i).getRating() - rating) <= tolerance) {
                result.add(movies.get(i));
            } else {
                // si se sale de la tolerancia, break
                break;
            }
        }

    }
    else {
        // busqueda lineal
        for (Movie movie : this.movies) {
            if (Math.abs(movie.getRating() - rating) <= tolerance) {
                result.add(movie);
                }
            }
        }
        return result;
    }

    public ArrayList<Movie> getMoviesByDirector(String director) {
        ArrayList<Movie> result = new ArrayList<>();
        if ("director".equals(sortedByAttribute)) {
            int index = Collections.binarySearch(movies, new Movie(null, director, null, 0, 0),
                    new DirectorComparador());
            if (index >= 0) {
                result.add(movies.get(index));
                for (int i = index - 1; i >= 0 && movies.get(i).getDirector().equals(director); i--) {
                    result.add(movies.get(i));
                }
                for (int i = index + 1; i < movies.size() && movies.get(i).getDirector().equals(director); i++) {
                    result.add(movies.get(i));
                }
            }
        } else {
            for (Movie movie : this.movies) {
                if (movie.getDirector().equals(director)) {
                    result.add(movie);
                }
            }
        }
        return result;
    }

    public ArrayList<Movie> getMoviesByGenre(String genre) {
        ArrayList<Movie> result = new ArrayList<>();
        if ("genre".equals(sortedByAttribute)) {
            int index = Collections.binarySearch(movies, new Movie(null, null, genre, 0, 0), new GeneroComparador());
            if (index >= 0) {
                result.add(movies.get(index));
                for (int i = index - 1; i >= 0 && movies.get(i).getGenre().equals(genre); i--) {
                    result.add(movies.get(i));
                }
                for (int i = index + 1; i < movies.size() && movies.get(i).getGenre().equals(genre); i++) {
                    result.add(movies.get(i));
                }
            }
        } else {
            for (Movie movie : this.movies) {
                if (movie.getGenre().equals(genre)) {
                    result.add(movie);
                }
            }
        }
        return result;
    }

    public ArrayList<Movie> getMoviesByYear(int year) {
        ArrayList<Movie> result = new ArrayList<>();
        if ("year".equals(sortedByAttribute)) {
            int index = Collections.binarySearch(movies, new Movie(null, null, null, year, 0), new AnnioComparador());
            if (index >= 0) {
                result.add(movies.get(index));
                for (int i = index - 1; i >= 0 && movies.get(i).getReleaseYear() == year; i--) {
                    result.add(movies.get(i));
                }
                for (int i = index + 1; i < movies.size() && movies.get(i).getReleaseYear() == year; i++) {
                    result.add(movies.get(i));
                }
            }
        } else {
            for (Movie movie : this.movies) {
                if (movie.getReleaseYear() == year) {
                    result.add(movie);
                }
            }
        }
        return result;
    }
}