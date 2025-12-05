import java.util.ArrayList;

public class Question {
    private String questionText;
    private ArrayList<String> options;
    private char correctAnswer;

    public Question(String questionText, ArrayList<String> options, char correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public ArrayList<String> getOptions() {
        return options;
    }

    public boolean isCorrect(char answer) {
        return Character.toUpperCase(answer) == Character.toUpperCase(correctAnswer);
    }
}