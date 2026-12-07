package byteflix;

import byteflix.models.Episode;
import byteflix.models.Movie;
import byteflix.models.Serie;
import byteflix.services.RecomendationFilter;
import byteflix.services.TimeCalculator;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Movie movie1 = new Movie();
        movie1.setName("Avengers: Endgame");
        movie1.setReleaseYear(2019);
        movie1.avaluate(10);
        movie1.showMovie();

        Movie movie2 = new Movie();
        movie2.setName("Clayface");
        movie2.setReleaseYear(2026);
        movie2.avaluate(10);

        System.out.println("Average rating: " + movie1.showRatingMedia());
        System.out.println("Total ratings: " + movie1.getTotalRating());

        Serie serie1 = new Serie();
        serie1.setName("Lost");
        serie1.setReleaseYear(2004);
        serie1.setSeasons(6);
        serie1.setSeasonEpisodes(20);
        serie1.setMinutesPerEpisode(45);

        serie1.showMovie();
        System.out.println("Screen time to binge: " + serie1.getScreenTime() + " minutes");

        Serie serie2 = new Serie();
        serie2.setName("Breaking Bad");
        serie2.setReleaseYear(2008);
        serie2.setSeasons(5);
        serie2.setSeasonEpisodes(12);
        serie2.setMinutesPerEpisode(47);

        serie2.showMovie();
        System.out.println("Screen time to binge: " + serie2.getScreenTime() + " minutes");

        movie1.setScreenTime(181);

        TimeCalculator calculator = new TimeCalculator();
        calculator.timerInclude(movie1);
        calculator.timerInclude(serie1);
        calculator.timerInclude(serie2);
        System.out.println("Total screen time: " + calculator.getTimer() + " minutes");

        RecomendationFilter filter = new RecomendationFilter();
        filter.filter(movie1);

        Episode episode = new Episode();
        episode.setNumber(1);
        episode.setSerie(serie1);
        episode.setTotalViews(100);

        ArrayList<Movie> movieList = new ArrayList<>();
        movieList.add(movie1);
        movieList.add(movie2);
        System.out.println("List size: " + movieList.size());
        System.out.println("First movie: " + movieList.get(0).getName());
        System.out.println(movieList);
        System.out.println("toString movie: " + movieList.get(0).toString());
    }
}