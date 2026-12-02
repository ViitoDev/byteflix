package byteflix.services;

public class RecomendationFilter {
    private String recomendation;

    public void filter(Classify classify){
        if (classify.getClassify() >= 4){
            System.out.println("Best of the moment");
        } else if (classify.getClassify() >= 2) {
            System.out.println("Well-regarded at the moment");
        } else {
            System.out.println("Add to watch later");
        }
    }
}
