package byteflix.models;

import byteflix.services.Classify;

public class Movie extends Title implements Classify {
    private String director;

    public Movie(String name, int releaseYear) {
        super(name, releaseYear);
    }


    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public int getClassify() {
        return (int) showRatingMedia() / 2;
    }

    @Override
    public String toString() {
        return "Filme: " + this.getName() + " (" + this.getReleaseYear() + ")";
    }
}
