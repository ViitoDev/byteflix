package byteflix.models;

public class Title implements Comparable<Title>{
    public String name;
    int releaseYear;
    boolean planIncluded;
    private double ratings;
    private int totalRating;
    int screenTime;

    public Title(String name, int releaseYear) {
        this.name = name;
        this.releaseYear = releaseYear;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public boolean isPlanIncluded() {
        return planIncluded;
    }

    public void setPlanIncluded(boolean planIncluded) {
        this.planIncluded = planIncluded;
    }

    public double getRatings() {
        return ratings;
    }

    public void setRatings(double ratings) {
        this.ratings = ratings;
    }

    public void setTotalRating(int totalRating) {
        this.totalRating = totalRating;
    }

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

    @Override
    public int compareTo(Title otherTitle) {
        return this.getName().compareTo(otherTitle.getName());
    }
}
