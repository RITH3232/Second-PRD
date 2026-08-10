public class Main {
    public static void main(String[] args) {

        String realUsername = "learner01";
        int realPin = 4521;

        String attemptUsername1 = "learner01";
        int attemptPin1 = 1111;

        String attemptUsername2 = "learner01";
        int attemptPin2 = 4521;

        String attemptUsername3 = "learner02";
        int attemptPin3 = 4521;

        int attemptNumber = 0;
        boolean success = false;
        boolean locked = false;

        System.out.println("LOGIN SECURITY REPORT");
        System.out.println();

        while (attemptNumber < 3 && !success) {

            attemptNumber++;

            String typedUsername;
            int typedPin;

            if (attemptNumber == 1) {
                typedUsername = attemptUsername1;
                typedPin = attemptPin1;
            } else if (attemptNumber == 2) {
                typedUsername = attemptUsername2;
                typedPin = attemptPin2;
            } else {
                typedUsername = attemptUsername3;
                typedPin = attemptPin3;
            }

            boolean usernameMatch = typedUsername.equals(realUsername);
            boolean pinMatch = typedPin == realPin;

            success = usernameMatch && pinMatch;

            System.out.println("Attempt " + attemptNumber);
            System.out.println("Username Status: " + (usernameMatch ? "Correct" : "Incorrect"));
            System.out.println("PIN Status: " + (pinMatch ? "Correct" : "Incorrect"));
            System.out.println("Login Result: " + (success ? "Successful" : "Failed"));

            int attemptsLeft = 3 - attemptNumber;

            if (success) {
                System.out.println();
                System.out.println("Welcome, " + realUsername + ".");
            } else if (attemptNumber == 3) {
                locked = true;
                System.out.println("Remaining Attempts: 0");
                System.out.println("Account Lock Status: Locked");
                System.out.println();
                System.out.println("Final Message: Account locked after 3 failed attempts.");
            } else {
                System.out.println("Remaining Attempts: " + attemptsLeft);
                System.out.println();
            }
        }
    }
}
