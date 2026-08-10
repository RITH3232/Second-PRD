public class Main {
    public static void main(String[] args) {

        int firstNumber = 12;
        int secondNumber = 5;

        int op1 = 1;   // Addition
        int op2 = 6;   // Increment First Number
        int op3 = 8;   // Compare Numbers
        int op4 = 9;   // Change Sign
        int op5 = 10;  // Exit

        System.out.println("Initial First Number: " + firstNumber);
        System.out.println("Initial Second Number: " + secondNumber);
        System.out.println();

        int stepNumber = 1;
        boolean keepGoing = true;

        do {

            int menuChoice;
            if (stepNumber == 1) {
                menuChoice = op1;
            } else if (stepNumber == 2) {
                menuChoice = op2;
            } else if (stepNumber == 3) {
                menuChoice = op3;
            } else if (stepNumber == 4) {
                menuChoice = op4;
            } else {
                menuChoice = op5;
            }

            switch (menuChoice) {
                case 1:
                    System.out.println("Selected Operation: Addition");
                    System.out.println("Result: " + (firstNumber + secondNumber));
                    break;

                case 2:
                    System.out.println("Selected Operation: Subtraction");
                    System.out.println("Result: " + (firstNumber - secondNumber));
                    break;

                case 3:
                    System.out.println("Selected Operation: Multiplication");
                    System.out.println("Result: " + (firstNumber * secondNumber));
                    break;

                case 4:
                    System.out.println("Selected Operation: Division");
                    if (secondNumber == 0) {
                        System.out.println("Result: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + ((double) firstNumber / secondNumber));
                    }
                    break;

                case 5:
                    System.out.println("Selected Operation: Remainder");
                    if (secondNumber == 0) {
                        System.out.println("Result: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (firstNumber % secondNumber));
                    }
                    break;

                case 6:
                    System.out.println("Selected Operation: Increment First Number");
                    firstNumber = firstNumber + 1;
                    System.out.println("Updated First Number: " + firstNumber);
                    break;

                case 7:
                    System.out.println("Selected Operation: Decrement Second Number");
                    secondNumber = secondNumber - 1;
                    System.out.println("Updated Second Number: " + secondNumber);
                    break;

                case 8:
                    System.out.println("Selected Operation: Compare Numbers");
                    if (firstNumber > secondNumber) {
                        System.out.println("Result: First number is greater.");
                    } else if (secondNumber > firstNumber) {
                        System.out.println("Result: Second number is greater.");
                    } else {
                        System.out.println("Result: Both numbers are equal.");
                    }
                    break;

                case 9:
                    System.out.println("Selected Operation: Change Sign");
                    firstNumber = -firstNumber;
                    System.out.println("Updated First Number: " + firstNumber);
                    break;

                case 10:
                    System.out.println("Selected Operation: Exit");
                    System.out.println("Operator Explorer Closed.");
                    keepGoing = false;
                    break;

                default:
                    System.out.println("Invalid menu choice.");
                    break;
            }

            System.out.println();

            stepNumber++;

        } while (keepGoing);
    }
}
