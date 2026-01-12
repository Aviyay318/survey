public abstract class Question {
    private String question;
    private boolean isDemographic;
    private boolean isMust;

public Question(String question,boolean isDemographic,boolean isMust){
    this.question = question;
    this.isDemographic = isDemographic;
    if (isDemographic){
        this.isMust = true;
    }else {
        this.isMust = isMust;
    }

//    this.isMust = isDemographic ? true : isMust;
}
}
