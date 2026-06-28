package QuizGame;


import java.util.Scanner; 

/**
 * A simple Java Quiz Game simulation.
 * This program prompts users with multiple-choice questions,
 * validates input, and calculates a final percentage score.
 */
public class QuizGame {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int correctCount = 0;
        int totalQuestions = 5;

        System.out.println("******************************************");
        System.out.println("   WELCOME TO THE JAVA PROGRAMMING QUIZ   ");
        System.out.println("******************************************");
        System.out.println("Instructions: Type the letter (A, B, C, or D) for your answer.\n");

        // Question 1
        System.out.println("1. Which component is known as the 'heart' of the Java execution engine?");
        System.out.println("A. JDK\nB. JVM\nC. JRE\nD. Javadoc");
        correctCount += processAnswer(input.next(), 'B');

        // Question 2
        System.out.println("\n2. Which data type is used to store decimal numbers in Java?");
        System.out.println("A. int\nB. boolean\nC. float\nD. long");
        correctCount += processAnswer(input.next(), 'C');

        // Question 3
        System.out.println("\n3. What is the result of the expression: 5 + 2 * 3?");
        System.out.println("A. 21\nB. 11\nC. 10\nD. 15");
        correctCount += processAnswer(input.next(), 'B');

        // Question 4
        System.out.println("\n4. Which identifier is NOT valid in Java?");
        System.out.println("A. _variable\nB. $price\nC. 123total\nD. myValue");
        correctCount += processAnswer(input.next(), 'C');

        // Question 5
        System.out.println("\n5. Which operator is used to find the remainder of a division?");
        System.out.println("A. %\nB. /\nC. &\nD. #");
        correctCount += processAnswer(input.next(), 'A');

        // Final Score Computation
        double percentage = ((double) correctCount / totalQuestions) * 100;

        System.out.println("\n******************************************");
        System.out.println("Quiz Completed!");
        System.out.println("Correct Answers: " + correctCount + "/" + totalQuestions);
        System.out.println("Final Score: " + percentage + "%");
        System.out.println("******************************************");

        input.close();
    }

    /**
     * This method validates user input and checks it against the correct answer.
     * Uses Switch Case for input validation and logic processing.
     */
    public static int processAnswer(String userInput, char correctAnswer) {
        char choice = userInput.toUpperCase().charAt(0);

        // Input Validation and Logic using Switch Case
        switch (choice) {
            case 'A':
            case 'B':
            case 'C':
            case 'D':
                // Check if user choice matches the correct answer using an IF statement
                if (choice == correctAnswer) {
                    System.out.println("Result: Correct!");
                    return 1;
                } else {
                    System.out.println("Result: Incorrect. The correct answer was " + correctAnswer);
                    return 0;
                }
            default:
                System.out.println("Invalid Input! Non-ABCD choice recorded as incorrect.");
                return 0;
        }
    }
}