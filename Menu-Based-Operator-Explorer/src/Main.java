public class Main {
    public static void main(String[] args) {

        int num1 = 12;
        int num2 = 5;

        // hard-coded sequence of menu choices to run through
        int choice1 = 1;   // Addition
        int choice2 = 6;   // Increment First Number
        int choice3 = 8;   // Compare Numbers
        int choice4 = 9;   // Change Sign
        int choice5 = 10;  // Exit

        System.out.println("Initial First Number: " + num1);
        System.out.println("Initial Second Number: " + num2);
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
            } else {
                choice = choice5;
            }

            switch (choice) {
                case 1:
                    System.out.println("Selected Operation: Addition");
                    System.out.println("Result: " + (num1 + num2));
                    break;

                case 2:
                    System.out.println("Selected Operation: Subtraction");
                    System.out.println("Result: " + (num1 - num2));
                    break;

                case 3:
                    System.out.println("Selected Operation: Multiplication");
                    System.out.println("Result: " + (num1 * num2));
                    break;

                case 4:
                    System.out.println("Selected Operation: Division");
                    if (num2 == 0) {
                        System.out.println("Result: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + ((double) num1 / num2));
                    }
                    break;

                case 5:
                    System.out.println("Selected Operation: Remainder");
                    if (num2 == 0) {
                        System.out.println("Result: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (num1 % num2));
                    }
                    break;

                case 6:
                    System.out.println("Selected Operation: Increment First Number");
                    num1++;
                    System.out.println("Updated First Number: " + num1);
                    break;

                case 7:
                    System.out.println("Selected Operation: Decrement Second Number");
                    num2--;
                    System.out.println("Updated Second Number: " + num2);
                    break;

                case 8:
                    System.out.println("Selected Operation: Compare Numbers");
                    if (num1 > num2) {
                        System.out.println("Result: First number is greater.");
                    } else if (num2 > num1) {
                        System.out.println("Result: Second number is greater.");
                    } else {
                        System.out.println("Result: Both numbers are equal.");
                    }
                    break;

                case 9:
                    System.out.println("Selected Operation: Change Sign");
                    num1 = -num1;
                    System.out.println("Updated First Number: " + num1);
                    break;

                case 10:
                    System.out.println("Selected Operation: Exit");
                    System.out.println("Operator Explorer Closed.");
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
