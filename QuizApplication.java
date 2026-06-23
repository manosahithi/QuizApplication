import java.util.Scanner;

class Question {
    String question;
    String option1, option2, option3, option4;
    int correctAnswer;

    Question(String question, String option1, String option2,
             String option3, String option4, int correctAnswer) {
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctAnswer = correctAnswer;
    }

    public boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }

    public void displayQuestion() {
        System.out.println("\n" + question);
        System.out.println("1. " + option1);
        System.out.println("2. " + option2);
        System.out.println("3. " + option3);
        System.out.println("4. " + option4);
    }
}

public class QuizApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new Question(
                "Which language is used for Java programming?",
                "Python", "Java", "C#", "PHP", 2),

            new Question(
                "Who developed Java?",
                "Microsoft", "Google", "Sun Microsystems", "Apple", 3),

            new Question(
                "Which keyword is used to create an object?",
                "new", "class", "object", "create", 1),

            new Question(
                "Which method is the entry point of a Java program?",
                "start()", "run()", "main()", "execute()", 3),

            new Question(
                "Java is a?",
                "Platform Independent", "Operating System",
                "Database", "Compiler", 1)
        };

        int score = 0;

        System.out.println("=================================");
        System.out.println("      JAVA QUIZ APPLICATION");
        System.out.println("=================================");

        for (int i = 0; i < questions.length; i++) {
            questions[i].displayQuestion();

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (questions[i].checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\n=================================");
        System.out.println("Quiz Completed");
        System.out.println("Your Score: " + score + "/" + questions.length);

        double percentage = (double) score / questions.length * 100;
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Grade: A");
        } else if (percentage >= 60) {
            System.out.println("Grade: B");
        } else if (percentage >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        sc.close();
    }
}