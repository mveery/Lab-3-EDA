package algoritmos;

import modelos.Movie;
import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSort {
    public static void sort(ArrayList<Movie> movies, Comparator<Movie> comparador) {
        int n = movies.size();
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (comparador.compare(movies.get(j), movies.get(min_idx)) < 0) {
                    min_idx = j;
                }
            }
            Movie temp = movies.get(min_idx);
            movies.set(min_idx, movies.get(i));
            movies.set(i, temp);
        }
    }
}