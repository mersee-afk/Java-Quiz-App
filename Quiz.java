import java.util.*;

public class Quiz {
    static ArrayList<Question> questions = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        // Sample questions
        questions.add(new Question("Capital of India?", new String[]{"Delhi","Mumbai","Kolkata","Chennai"}, 0));
        questions.add(new Question("5 + 3 = ?", new String[]{"5","8","10","7"}, 1));

        System.out.println("Welcome to Online Quiz System");
        int score = takeQuiz();
        System.out.println("Your score: " + score + "/" + questions.size());
    }

    static int takeQuiz(){
        int score = 0;
        for(Question q : questions){
            System.out.println(q);
            System.out.print("Enter your answer (1-4): ");
            int ans = sc.nextInt() - 1;
            if(ans == q.getCorrectOption()){
                score++;
            }
        }
        return score;
    }
}