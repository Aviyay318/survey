public class FreeAnswer extends Question{
    private String answer;
    private int maxSize;

    public FreeAnswer(String question,boolean isDemographic,boolean isMust){
        super(question,isDemographic,isMust);
        this.maxSize = 20;
    }

    public void setAnswer(String answer){
        if (answer.length()<=this.maxSize){
            this.answer = answer;
        }else {
            this.answer = answer.substring(0,this.maxSize);
        }
    }
}
