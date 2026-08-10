public class Main {
    public static void main(String[] args) {

        int number = 12;
        int compareNumber = 20;
        int divisibilityNumber = 3;

        // hard-coded sequence of menu choices
        int choice1 = 1;  // Positive, Negative or Zero
        int choice2 = 2;  // Even or Odd
        int choice3 = 3;  // Divisibility
        int choice4 = 5;  // Increment
        int choice5 = 7;  // Change Sign
        int choice6 = 8;  // Display Current Value
        int choice7 = 9;  // Exit

        System.out.println("Starting Number: " + number);
        System.out.println();

        int step = 1;
        boolean running = true;

        do {

            int choice;
            if (step == 1) {
                choice = choice1;
            } else if (step == 2) {
                choice = choice2;
            } else if (step == 3) {
                choice = choice3;
            } else if (step == 4) {
                choice = choice4;
            } else if (step == 5) {
                choice = choice5;
            } else if (step == 6) {
                choice = choice6;
            } else {
                choice = choice7;
            }

            switch (choice) {
                case 1:
                    System.out.println("Selected Operation: Positive, Negative or Zero");
                    if (number > 0) {
                        System.out.println("Result: Positive Number");
                    } else if (number < 0) {
                        System.out.println("Result: Negative Number");
                    } else {
                        System.out.println("Result: Zero");
                    }
                    break;

                case 2:
                    System.out.println("Selected Operation: Even or Odd");
                    System.out.println("Result: " + (number % 2 == 0 ? "Even Number" : "Odd Number"));
                    break;

                case 3:
                    System.out.println("Selected Operation: Divisibility");
                    if (divisibilityNumber != 0 && number % divisibilityNumber == 0) {
                        System.out.println("Result: " + number + " is divisible by " + divisibilityNumber);
                    } else {
                        System.out.println("Result: " + number + " is not divisible by " + divisibilityNumber);
                    }
                    break;

                case 4:
                    System.out.println("Selected Operation: Compare with Another Number");
                    if (number > compareNumber) {
                        System.out.println("Result: Number is greater than " + compareNumber);
                    } else if (number < compareNumber) {
                        System.out.println("Result: Number is smaller than " + compareNumber);
                    } else {
                        System.out.println("Result: Both numbers are equal");
                    }
                    break;

                case 5:
                    System.out.println("Selected Operation: Increment");
                    number++;
                    System.out.println("Updated Number: " + number);
                    break;

                case 6:
                    System.out.println("Selected Operation: Decrement");
                    number--;
                    System.out.println("Updated Number: " + number);
                    break;

                case 7:
                    System.out.println("Selected Operation: Change Sign");
                    number = -number;
                    System.out.println("Updated Number: " + number);
                    break;

                case 8:
                    System.out.println("Selected Operation: Display Current Value");
                    System.out.println("Current Number: " + number);
                    break;

                case 9:
                    System.out.println("Selected Operation: Exit");
                    System.out.println("Number Analyser Closed.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid menu choice.");
                    break;
            }

            System.out.println();

            step++;

        } while (running);
    }
}
