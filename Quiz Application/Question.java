// Question.java
public class Question {
    private String prompt;
    private String[] options;
    private char correct; // 'A','B','C','D'

    public Question(String prompt, String[] options, char correct) {
        this.prompt = prompt;
        this.options = options;
        this.correct = Character.toUpperCase(correct);
    }

    public void display(int number) {
        System.out.println("Q" + number + ". " + prompt);
        char opt = 'A';
        for (String o : options) {
            System.out.println("  " + opt + ") " + o);
            opt++;
        }
    }

    public boolean isCorrect(char answer) {
        return Character.toUpperCase(answer) == correct;
    }
}