import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Quiz {
    private Player player;
    private ArrayList<Question> questions;
    private int currentQuestionIndex;
    private Scanner scanner;

    public Quiz(Player player) {
        this.player = player;
        this.questions = new ArrayList<>();
        this.currentQuestionIndex = 0;
        this.scanner = new Scanner(System.in);
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void shuffleQuestions() {
        Collections.shuffle(questions);
    }

    public void start() {
        System.out.println("Velkommen " + player.getName() + "!");
        System.out.println("Quizzen starter nu!\n");
        shuffleQuestions();

        while (hasMoreQuestions()) {
            showNextQuestion();
        }

        displayResult();
    }

    public void showNextQuestion() {
        Question currentQuestion = questions.get(currentQuestionIndex);

        System.out.println("Spørgsmål " + (currentQuestionIndex + 1) + " af " + questions.size());
        System.out.println(currentQuestion.getQuestionText());

        ArrayList<String> options = currentQuestion.getOptions();
        char[] labels = {'A', 'B', 'C', 'D'};
        for (int i = 0; i < options.size(); i++) {
            System.out.println(labels[i] + ") " + options.get(i));
        }

        char answer = getValidAnswer();
        checkAnswer(answer);
        currentQuestionIndex++;
        System.out.println();
    }

    private char getValidAnswer() {
        char answer;
        while (true) {
            System.out.print("Dit svar (A-D): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() == 1 && "ABCD".contains(input)) {
                answer = input.charAt(0);
                break;
            } else {
                System.out.println("Ugyldigt svar! Vælg A, B, C eller D.");
            }
        }
        return answer;
    }

    public boolean checkAnswer(char answer) {
        Question currentQuestion = questions.get(currentQuestionIndex);
        boolean correct = currentQuestion.isCorrect(answer);

        if (correct) {
            player.addPoint();
            System.out.println("✓ Rigtigt!");
        } else {
            System.out.println("✗ Forkert!");
        }

        System.out.println("Din score: " + player.getScore() + "/" + (currentQuestionIndex + 1));
        return correct;
    }

    public boolean hasMoreQuestions() {
        return currentQuestionIndex < questions.size();
    }

    public void displayResult() {
        int score = player.getScore();
        int total = questions.size();

        System.out.println("=================================");
        System.out.println("Quiz afsluttet!");
        System.out.println(player.getName() + ", du fik " + score + " ud af " + total + " rigtige!");
        System.out.println("=================================");

        String message = getResultMessage(score, total);
        System.out.println(message);
    }

    private String getResultMessage(int score, int total) {
        if (score >= 8) {
            return "Fremragende! Du mestrer Java!";
        } else if (score >= 6) {
            return "Godt klaret!";
        } else if (score >= 4) {
            return "Okay resultat. Øv mere!";
        } else {
            return "Tid til genopfriskning!";
        }
    }
}