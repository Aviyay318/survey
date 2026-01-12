public class Survey {
    private String name;
    private Question [] questions;

    public Survey(int numberOfQuestion){
        if (numberOfQuestion<=10 && numberOfQuestion>0){
            this.questions = new Question[numberOfQuestion];
        }else {
            this.questions = new Question[10];
        }

    }
}
