import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Java Quiz ===");
        System.out.print("Indtast dit navn: ");
        String name = scanner.nextLine();

        Player player = new Player(name);
        Quiz quiz = new Quiz(player);

        // Tilføj spørgsmål
        addQuestions(quiz);

        // Start quizze
        quiz.start();

        scanner.close();
    }

    private static void addQuestions(Quiz quiz) {
        // Spørgsmål 1: Variabler
        quiz.addQuestion(new Question(
                "Hvilken datatype bruges til heltal i Java?",
                new ArrayList<>(Arrays.asList("String", "int", "double", "boolean")),
                'B'
        ));

        // Spørgsmål 2: Løkker
        quiz.addQuestion(new Question(
                "Hvilken løkke bruges når man ikke ved hvor mange gange den skal køre?",
                new ArrayList<>(Arrays.asList("for", "while", "if", "switch")),
                'B'
        ));

        // Spørgsmål 3: If-statements
        quiz.addQuestion(new Question(
                "Hvad returnerer '5 > 3' i Java?",
                new ArrayList<>(Arrays.asList("5", "3", "true", "false")),
                'C'
        ));

        // Spørgsmål 4: Arrays
        quiz.addQuestion(new Question(
                "Hvordan opretter man et array med 5 heltal?",
                new ArrayList<>(Arrays.asList("int[] arr = new int[5]", "int arr = 5", "array[5] arr", "int[5] arr")),
                'A'
        ));

        // Spørgsmål 5: ArrayList
        quiz.addQuestion(new Question(
                "Hvilken metode bruges til at tilføje et element til en ArrayList?",
                new ArrayList<>(Arrays.asList("insert()", "add()", "put()", "append()")),
                'B'
        ));

        // Spørgsmål 6: Metoder
        quiz.addQuestion(new Question(
                "Hvad betyder 'void' i en metode?",
                new ArrayList<>(Arrays.asList("Metoden er tom", "Metoden returnerer ingenting", "Metoden er privat", "Metoden er statisk")),
                'B'
        ));

        // Spørgsmål 7: Klasser
        quiz.addQuestion(new Question(
                "Hvad bruges en constructor til?",
                new ArrayList<>(Arrays.asList("At slette objekter", "At oprette objekter", "At sammenligne objekter", "At kopiere objekter")),
                'B'
        ));

        // Spørgsmål 8: Datatyper
        quiz.addQuestion(new Question(
                "Hvilken datatype bruges til decimaltal?",
                new ArrayList<>(Arrays.asList("int", "String", "double", "char")),
                'C'
        ));

        // Spørgsmål 9: For-løkke
        quiz.addQuestion(new Question(
                "Hvad printer 'for(int i=0; i<3; i++) System.out.print(i);'?",
                new ArrayList<>(Arrays.asList("123", "012", "0123", "321")),
                'B'
        ));

        // Spørgsmål 10: Objekter
        quiz.addQuestion(new Question(
                "Hvordan kalder man en metode på et objekt 'player'?",
                new ArrayList<>(Arrays.asList("player->getName()", "player.getName()", "getName(player)", "player::getName()")),
                'B'
        ));
    }
}