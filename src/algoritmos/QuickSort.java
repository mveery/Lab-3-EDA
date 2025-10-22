package algoritmos;

import modelos.Movie;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class QuickSort {
    private static int partition(ArrayList<Movie> movies, int low, int high, Comparator<Movie> comparador) {
        Movie pivot = movies.get(high);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (comparador.compare(movies.get(j), pivot) <= 0) {
                i++;
                Collections.swap(movies, i, j);
            }
        }
        Collections.swap(movies, i + 1, high);
        return i + 1;
    }

    private static void quickSort(ArrayList<Movie> movies, int low, int high, Comparator<Movie> comparador) {
        if (low < high) {
            int pi = partition(movies, low, high, comparador);
            quickSort(movies, low, pi - 1, comparador);
            quickSort(movies, pi + 1, high, comparador);
        }
    }

    public static void sort(ArrayList<Movie> movies, Comparator<Movie> comparador) {
        quickSort(movies, 0, movies.size() - 1, comparador);
    }
}