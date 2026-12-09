package byteflix.main;

import byteflix.models.Movie;
import byteflix.models.Serie;
import byteflix.models.Title;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainWithLists {
    public static void main(String[] args) {
        Movie movie1 = new Movie("Avengers: Endgame", 2019);
        movie1.avaluate(9);

        Movie movie2 = new Movie("Clayface", 2026);
        movie2.avaluate(6);

        var movie3 = new Movie("Interstellar", 2014);
        movie3.avaluate(10);

        Serie serie1 = new Serie("Lost", 2004);

        ArrayList<Title> list = new ArrayList<>();
        list.add(movie3);
        list.add(movie1);
        list.add(movie2);
        list.add(serie1);

        for(Title item : list){
            System.out.println(item.getName());
            if (item instanceof Movie movie && movie.getClassify() > 2) {
                System.out.println("Classify: " + movie.getClassify());
            }
        }

        Collections.sort(list);
        System.out.println("Organized movies: ");
        System.out.println(list);

        System.out.println();

        list.sort(Comparator.comparing(Title::getReleaseYear));
        System.out.println("Release Year organized movies: ");
        System.out.println(list);
    }
}
