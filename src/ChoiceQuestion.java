public abstract class ChoiceQuestion extends Question{
    private String [] multipleAnswer;
    private int maxAnswer;


    public ChoiceQuestion(String question,boolean isDemographic,boolean isMust,String [] multipleAnswer,int maxAnswer){
        super(question,isDemographic,isMust);
        this.maxAnswer = maxAnswer;
        this.multipleAnswer = filterMultipleAnswers(multipleAnswer);
    }

    private String [] filterMultipleAnswers(String [] multipleAnswer){
        boolean isDup = false;
        int count = 0;
        for (int i = 0; i < multipleAnswer.length; i++) {
            for (int j = i+1; j < multipleAnswer.length; j++) {
                if (multipleAnswer[i].equals(multipleAnswer[j])){
                    isDup = true;
                    break;
                }
            }
            if (!isDup){
               count++;
            }
           isDup = false;
        }
        count++;

        String [] tempAnswer = new String [count];
        int index = 0 ;
        for (int i = 0; i < multipleAnswer.length; i++) {
            for (int j = i+1; j < multipleAnswer.length; j++) {
                if (multipleAnswer[i].equals(multipleAnswer[j])){
                    isDup = true;
                    break;
                }
            }
            if (!isDup){
                tempAnswer[index] = multipleAnswer[i];
                index++;
            }
            isDup = false;
        }
       tempAnswer[index] = multipleAnswer[multipleAnswer.length-1];
        return tempAnswer;

    }


}
