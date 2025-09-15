package test1;
import java.util.Scanner;

public class QuizSystem {
   
    int score = 0;

    public void startQuiz() {
        Scanner scanner = new Scanner(System.in);

       
        String[] questions = {
            "1. What is the capital of India?\n a) Mumbai\n b) Delhi\n c) Chennai\n d) Kolkata",
            "2. What is 5 + 7?\n a) 10\n b) 11\n c) 12\n d) 13",
            "3. Which language is used for Android development?\n a) Python\n b) Java\n c) C++\n d) Ruby",
            "4. What color do you get by mixing red and blue?\n a) Green\n b) Purple\n c) Yellow\n d) Orange",
            "5. What is the boiling point of water (in °C)?\n a) 90\n b) 100\n c) 110\n d) 120"
        };

        char[] correctAnswers = {'b', 'c', 'b', 'b', 'b'}; 

        
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.print("Your answer (a/b/c/d): ");

           
            char answer = scanner.next().toLowerCase().charAt(0);

            
            switch (answer) {
                case 'a':
                case 'b':
                case 'c':
                case 'd':
                    if (answer == correctAnswers[i]) {
                        score++; 
                        System.out.println("Correct!\n");
                    } else {
                        System.out.println("Wrong! Correct answer: " + correctAnswers[i] + "\n");
                    }
                    break;
                default:
                    System.out.println("Invalid option. Moving to next question.\n");
                    break;
            }
        }

        
        String result = (score >= 3) ? "PASS" : "FAIL";

        
        System.out.println("Your final score is: " + score + " out of " + questions.length);
        System.out.println("You " + result + " the quiz.");

        scanner.close();
    }

    public static void main(String[] args) {
        QuizSystem quiz = new QuizSystem();
        quiz.startQuiz();
    }
}
