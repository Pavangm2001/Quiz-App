import java.util.Scanner;

public class Quiz {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int score = 0;
            String answer;

            System.out.println("=== Welcome to the Simple Java Quiz ===");

            // Question 1
            System.out.println("\n1. Who invented Java Programming?");
            System.out.println("A. Dennis Ritchie");
            System.out.println("B. James Gosling");
            System.out.println("C. Bjarne Stroustrup");
            System.out.println("D. Guido van Rossum");
            System.out.print("Enter your answer (A/B/C/D): ");
            answer = sc.nextLine();

            if (answer.equalsIgnoreCase("B")) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: B. James Gosling");
            }

            // Question 2
            System.out.println("\n2. Which keyword is used to inherit a class in Java?");
            System.out.println("A. implements");
            System.out.println("B. this");
            System.out.println("C. extends");
            System.out.println("D. import");
            System.out.print("Enter your answer (A/B/C/D): ");
            answer = sc.nextLine();

            if (answer.equalsIgnoreCase("C")) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: C. extends");
            }

            // Question 3
            System.out.println("\n3. Which data type is used to create a variable that stores text?");
            System.out.println("A. int");
            System.out.println("B. String");
            System.out.println("C. char");
            System.out.println("D. boolean");
            System.out.print("Enter your answer (A/B/C/D): ");
            answer = sc.nextLine();

            if (answer.equalsIgnoreCase("B")) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: B. String");
            }

            // Question 4
            System.out.println("\n4. Which method is used to start a Java program?");
            System.out.println("A. run()");
            System.out.println("B. start()");
            System.out.println("C. main()");
            System.out.println("D. execute()");
            System.out.print("Enter your answer (A/B/C/D): ");
            answer = sc.nextLine();

            if (answer.equalsIgnoreCase("C")) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: C. main()");
            }

            // Question 5
            System.out.println("\n5. Which of these is not a Java access modifier?");
            System.out.println("A. public");
            System.out.println("B. private");
            System.out.println("C. protected");
            System.out.println("D. internal");
            System.out.print("Enter your answer (A/B/C/D): ");
            answer = sc.nextLine();

            if (answer.equalsIgnoreCase("D")) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: D. internal");
            }

            // Final Score
            System.out.println("\n=== Quiz Completed ===");
            System.out.println("Your Score: " + score + "/5");

            if (score == 5) {
                System.out.println("🎉 Excellent! Perfect Score!");
            } else if (score >= 3) {
                System.out.println("👍 Good job!");
            } else {
                System.out.println("📘 Keep practicing to improve!");
            }

            sc.close();
        }
    }

