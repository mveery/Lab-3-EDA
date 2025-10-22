package algoritmos;

import modelos.Movie;
import java.util.ArrayList;
import java.util.Comparator;

public class InsertionSort {

    public static void sort(ArrayList<Movie> movies, Comparator<Movie> comparador) {
        int n = movies.size();
        for (int i = 1; i < n; ++i) {
            Movie key = movies.get(i);
            int j = i - 1;

            while (j >= 0 && comparador.compare(movies.get(j), key) > 0) {
                movies.set(j + 1, movies.get(j));
                j = j - 1;
            }
            movies.set(j + 1, key);
        }
    }
}