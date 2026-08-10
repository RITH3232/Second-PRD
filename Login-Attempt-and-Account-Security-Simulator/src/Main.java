public class Main {
    public static void main(String[] args) {

        String correctUsername = "learner01";
        int correctPin = 4521;

        String username1 = "learner01";
        int pin1 = 1111;

        String username2 = "learner01";
        int pin2 = 4521;

        String username3 = "learner02";
        int pin3 = 4521;

        int attempt = 0;
        boolean loginSuccess = false;
        boolean accountLocked = false;

        System.out.println("LOGIN SECURITY REPORT");
        System.out.println();

        do {
            attempt++;

            String usedUsername;
            int usedPin;

            if (attempt == 1) {
                usedUsername = username1;
                usedPin = pin1;
            } else if (attempt == 2) {
                usedUsername = username2;
                usedPin = pin2;
            } else {
                usedUsername = username3;
                usedPin = pin3;
            }

            boolean usernameCorrect = usedUsername.equals(correctUsername);
            boolean pinCorrect = usedPin == correctPin;

            loginSuccess = usernameCorrect && pinCorrect;

            System.out.println("Attempt " + attempt);
            System.out.println("Username Status: " + (usernameCorrect ? "Correct" : "Incorrect"));
            System.out.println("PIN Status: " + (pinCorrect ? "Correct" : "Incorrect"));
            System.out.println("Login Result: " + (loginSuccess ? "Successful" : "Failed"));

            int remaining = 3 - attempt;

            if (loginSuccess) {
                System.out.println();
                System.out.println("Welcome, " + correctUsername + ".");
            } else if (attempt == 3) {
                accountLocked = true;
                System.out.println("Remaining Attempts: 0");
                System.out.println("Account Lock Status: Locked");
                System.out.println();
                System.out.println("Final Message: Account locked after 3 failed attempts.");
            } else {
                System.out.println("Remaining Attempts: " + remaining);
                System.out.println();
            }

        } while (attempt < 3 && !loginSuccess);
    }
}
