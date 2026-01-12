public class SingleChoice extends ChoiceQuestion{
  private String answer;

  public SingleChoice(String question,boolean isDemographic,boolean isMust,String [] multipleAnswer){
     super(question,isDemographic,isMust,multipleAnswer,1);
  }
}
