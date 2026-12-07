package byteflix.models;

public class Title {
    public String name;
    int releaseYear;
    boolean planIncluded;
    private double ratings;
    private int totalRating;
    int screenTime;

    public String getName() {
        return name;
    }

    public int getTotalRating() {
        return totalRating;
    }

    public int getScreenTime() {
        return screenTime;
    }

    public void setScreenTime(int screenTime) {
        this.screenTime = screenTime;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void showMovie(){
        System.out.println("Movie: " + name);
        System.out.println("Release year: " + releaseYear);
    }

    public void avaluate(double note){
        ratings += note;
        totalRating += 1;
    }

    public double showRatingMedia (){
        return ratings / totalRating;
    }
}
