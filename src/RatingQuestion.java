public class RatingQuestion extends Question{
    private int [] ratingChoice;
    private int answer;

    public RatingQuestion(String question,boolean isDemographic,boolean isMust){
        super(question,isDemographic,isMust);
       this.ratingChoice=new int[]{1,2,3,4,5};
    }
}
