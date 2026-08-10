public class Main {
    public static void main(String[] args) {

        int currentNumber = 12;
        int otherNumber = 20;
        int divisorNumber = 3;

        int menu1 = 1;  // Positive, Negative or Zero
        int menu2 = 2;  // Even or Odd
        int menu3 = 3;  // Divisibility
        int menu4 = 5;  // Increment
        int menu5 = 7;  // Change Sign
        int menu6 = 8;  // Display Current Value
        int menu7 = 9;  // Exit

        System.out.println("Starting Number: " + currentNumber);
        System.out.println();

        int stepNo = 1;
        boolean keepRunning = true;

        do {

            int selectedChoice;
            if (stepNo == 1) {
                selectedChoice = menu1;
            } else if (stepNo == 2) {
                selectedChoice = menu2;
            } else if (stepNo == 3) {
                selectedChoice = menu3;
            } else if (stepNo == 4) {
                selectedChoice = menu4;
            } else if (stepNo == 5) {
                selectedChoice = menu5;
            } else if (stepNo == 6) {
                selectedChoice = menu6;
            } else {
                selectedChoice = menu7;
            }

            switch (selectedChoice) {
                case 1:
                    System.out.println("Selected Operation: Positive, Negative or Zero");
                    if (currentNumber > 0) {
                        System.out.println("Result: Positive Number");
                    } else if (currentNumber < 0) {
                        System.out.println("Result: Negative Number");
                    } else {
                        System.out.println("Result: Zero");
                    }
                    break;

                case 2:
                    System.out.println("Selected Operation: Even or Odd");
                    System.out.println("Result: " + (currentNumber % 2 == 0 ? "Even Number" : "Odd Number"));
                    break;

                case 3:
                    System.out.println("Selected Operation: Divisibility");
                    if (divisorNumber != 0 && currentNumber % divisorNumber == 0) {
                        System.out.println("Result: " + currentNumber + " is divisible by " + divisorNumber);
                    } else {
                        System.out.println("Result: " + currentNumber + " is not divisible by " + divisorNumber);
                    }
                    break;

                case 4:
                    System.out.println("Selected Operation: Compare with Another Number");
                    if (currentNumber > otherNumber) {
                        System.out.println("Result: Number is greater than " + otherNumber);
                    } else if (currentNumber < otherNumber) {
                        System.out.println("Result: Number is smaller than " + otherNumber);
                    } else {
                        System.out.println("Result: Both numbers are equal");
                    }
                    break;

                case 5:
                    System.out.println("Selected Operation: Increment");
                    currentNumber = currentNumber + 1;
                    System.out.println("Updated Number: " + currentNumber);
                    break;

                case 6:
                    System.out.println("Selected Operation: Decrement");
                    currentNumber = currentNumber - 1;
                    System.out.println("Updated Number: " + currentNumber);
                    break;

                case 7:
                    System.out.println("Selected Operation: Change Sign");
                    currentNumber = -currentNumber;
                    System.out.println("Updated Number: " + currentNumber);
                    break;

                case 8:
                    System.out.println("Selected Operation: Display Current Value");
                    System.out.println("Current Number: " + currentNumber);
                    break;

                case 9:
                    System.out.println("Selected Operation: Exit");
                    System.out.println("Number Analyser Closed.");
                    keepRunning = false;
                    break;

                default:
                    System.out.println("Invalid menu choice.");
                    break;
            }

            System.out.println();

            stepNo++;

        } while (keepRunning);
    }
}
