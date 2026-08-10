public class Main {
    public static void main(String[] args) {

        int passingScore = 60;
        int maxAttempts = 3;

        int attempt = 0;
        boolean passed = false;
        int bestScore = 0;

        System.out.println("MOCK TEST ATTEMPT REPORT");
        System.out.println();

        do {
            attempt++;

            int score;
            int correct;
            int incorrect;

            if (attempt == 1) {
                score = 48;
                correct = 12;
                incorrect = 8;
            } else if (attempt == 2) {
                score = 57;
                correct = 14;
                incorrect = 6;
            } else {
                score = 68;
                correct = 17;
                incorrect = 3;
            }

            if (score > bestScore) {
                bestScore = score;
            }

            passed = score >= passingScore;

            System.out.println("Attempt " + attempt);
            System.out.println("Score: " + score);
            System.out.println("Correct Answers: " + correct);
            System.out.println("Incorrect Answers: " + incorrect);
            System.out.println("Result: " + (passed ? "Passed" : "Failed"));

            int remaining = maxAttempts - attempt;
            if (!passed && remaining > 0) {
                System.out.println("Remaining Attempts: " + remaining);
            }
            System.out.println();

        } while (attempt < maxAttempts && !passed);

        System.out.println("Best Score: " + bestScore);

        if (passed) {
            System.out.println("Final Result: MOCK TEST CLEARED");
            System.out.println("Message: Student passed on attempt " + attempt + ".");
        } else {
            System.out.println("Final Result: MOCK TEST NOT CLEARED");
            System.out.println("Message: Student could not pass in " + maxAttempts + " attempts. Please prepare and retry.");
        }
    }
}
