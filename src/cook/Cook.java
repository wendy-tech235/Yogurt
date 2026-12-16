package cook;

import java.util.Scanner;

public class Cook {
    private final Scanner scanner;

    /** Reads the user's choice from the keyboard. */
    public Cook() {
        this.scanner = new Scanner(System.in);
    }

    /** Reads the user's choice from the given scanner (used by tests). */
    public Cook(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getInput() {
        String input = scanner.nextLine().trim();
        return input;
    }

    public int chooseYourGrade() {
        System.out.println("Choose your grade:");
        System.out.println("  1 - Grade 1");
        System.out.println("  2 - Grade 2");
        System.out.println("  3 - Grade 3");
        System.out.println("  4 - Grade 4");
        System.out.println("  5 - Grade 5");

        while (true) {
            System.out.print("Enter a number (1-5): ");
            String input = getInput();
            try {
                int grade = Integer.parseInt(input);
                if (grade >= 1 && grade <= 5) {
                    System.out.println("You selected grade " + grade + ".");
                    return grade;
                }
            } catch (NumberFormatException e) {
                System.out.println("You must select an integer between 1-5");
            }
            System.out.println("Invalid choice \"" + input + "\". Please enter a number from 1 to 5.");
        }
    }


    public int add(int a, int b){
        return a + b;
    }

    public static void main(String[] args) {
        Cook cook = new Cook();
        int grade = cook.chooseYourGrade();
        System.out.println("Returned value: " + grade);
    }
}
