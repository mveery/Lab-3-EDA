package algoritmos;

import modelos.Movie;
import java.util.ArrayList;
import java.util.Arrays;

public class RadixSort {

    private static int getMaxRating(ArrayList<Movie> movies) {
        int max = 0;
        for (Movie movie : movies) {
            int ratingAsInt = (int) (movie.getRating() * 10);
            if (ratingAsInt > max) {
                max = ratingAsInt;
            }
        }
        return max;
    }

    private static void countingSort(ArrayList<Movie> movies, int exp) {
        int n = movies.size();
        Movie[] output = new Movie[n];
        int[] count = new int[10];
        Arrays.fill(count, 0);

        // Multipliqué por 10 para que los ratings se manejen como enteros, no me corre si uso decimales
        for (int i = 0; i < n; i++) {
            int ratingAsInt = (int) (movies.get(i).getRating() * 10);
            count[(ratingAsInt / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int ratingAsInt = (int) (movies.get(i).getRating() * 10);
            output[count[(ratingAsInt / exp) % 10] - 1] = movies.get(i);
            count[(ratingAsInt / exp) % 10]--;
        }

        for (int i = 0; i < n; i++) {
            movies.set(i, output[i]);
        }
    }

    public static void sortByRating(ArrayList<Movie> movies) {
        int m = getMaxRating(movies);
        for (int exp = 1; m / exp > 0; exp *= 10) {
            countingSort(movies, exp);
        }
    }
}