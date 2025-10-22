package algoritmos;

import modelos.Movie;
import java.util.ArrayList;
import java.util.Comparator;

public class MergeSort {

    public static void sort(ArrayList<Movie> movies, Comparator<Movie> comparador) {
        if (movies.size() <= 1) {
            return;
        }

        int mid = movies.size() / 2;
        ArrayList<Movie> left = new ArrayList<>(movies.subList(0, mid));
        ArrayList<Movie> right = new ArrayList<>(movies.subList(mid, movies.size()));

        sort(left, comparador);
        sort(right, comparador);

        merge(movies, left, right, comparador);
    }

    private static void merge(ArrayList<Movie> mainList, ArrayList<Movie> left, ArrayList<Movie> right, Comparator<Movie> comparador) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (comparador.compare(left.get(i), right.get(j)) <= 0) {
                mainList.set(k++, left.get(i++));
            } else {
                mainList.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) {
            mainList.set(k++, left.get(i++));
        }

        while (j < right.size()) {
            mainList.set(k++, right.get(j++));
        }
    }
}