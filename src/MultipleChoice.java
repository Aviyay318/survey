public class MultipleChoice extends ChoiceQuestion{
    private String [] answer;

    public MultipleChoice(String question,boolean isDemographic,boolean isMust,String [] multipleAnswer, int maxAnswer){
        super(question,isDemographic,isMust,multipleAnswer,maxAnswer);
    }
}
