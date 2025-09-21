public class Question {
    private String question;
    private String[] options;
    private int correctOption; // index 0-3

    public Question(String question, String[] options, int correctOption){
        this.question = question;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getQuestion(){ return question; }
    public String[] getOptions(){ return options; }
    public int getCorrectOption(){ return correctOption; }

    public String toString(){
        String s = question + "\n";
        for(int i=0; i<options.length; i++){
            s += (i+1) + ". " + options[i] + "\n";
        }
        return s;
    }
}
