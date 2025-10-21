// QuizApp.java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {
        List<Question> questions = loadQuestions();
        Scanner sc = new Scanner(System.in);
        int score = 0;
        int i = 1;

        System.out.println("=== Welcome to the Quiz ===");
        for (Question q : questions) {
            q.display(i++);
            System.out.print("Enter your choice (A/B/C/D): ");
            String s = sc.nextLine().trim();
            while (s.isEmpty() || "ABCDabcd".indexOf(s.charAt(0)) == -1) {
                System.out.print("Invalid. Enter A/B/C/D: ");
                s = sc.nextLine().trim();
            }
            char ans = s.charAt(0);
            if (q.isCorrect(ans)) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong.\n");
            }
        }

        System.out.println("Quiz finished!");
        System.out.println("Your score: " + score + " / " + questions.size());
        sc.close();
    }

    private static List<Question> loadQuestions() {
        List<Question> list = new ArrayList<>();
        // Add questions here. You can add more.
        list.add(new Question("Which language runs on the JVM?",
                new String[] {"Python", "Java", "C++", "Ruby"}, 'B'));
        list.add(new Question("Who developed Java?",
                new String[] {"Microsoft", "James Gosling", "Dennis Ritchie", "Bjarne Stroustrup"}, 'B'));
        list.add(new Question("Which keyword is used to create a subclass in Java?",
                new String[] {"implements", "extends", "inherits", "super"}, 'B'));
        list.add(new Question("Which method is the entry point of a Java program?",
                new String[] {"start()", "main()", "init()", "run()"}, 'B'));
        list.add(new Question("Which collection allows duplicates?",
                new String[] {"Set", "Map", "List", "None"}, 'C'));
        return list;
    }
}