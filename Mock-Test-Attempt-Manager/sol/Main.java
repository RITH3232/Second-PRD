public class Main {
    public static void main(String[] args) {

        int passMark = 60;
        int totalAttemptsAllowed = 3;

        int attemptNo = 0;
        boolean hasPassed = false;
        int highestScore = 0;

        System.out.println("MOCK TEST ATTEMPT REPORT");
        System.out.println();

        while (attemptNo < totalAttemptsAllowed && !hasPassed) {

            attemptNo++;

            int score;
            int correctAns;
            int wrongAns;

            if (attemptNo == 1) {
                score = 48;
                correctAns = 12;
                wrongAns = 8;
            } else if (attemptNo == 2) {
                score = 57;
                correctAns = 14;
                wrongAns = 6;
            } else {
                score = 68;
                correctAns = 17;
                wrongAns = 3;
            }

            highestScore = score > highestScore ? score : highestScore;

            hasPassed = score >= passMark;

            System.out.println("Attempt " + attemptNo);
            System.out.println("Score: " + score);
            System.out.println("Correct Answers: " + correctAns);
            System.out.println("Incorrect Answers: " + wrongAns);
            System.out.println("Result: " + (hasPassed ? "Passed" : "Failed"));

            int attemptsLeft = totalAttemptsAllowed - attemptNo;
            if (!hasPassed && attemptsLeft > 0) {
                System.out.println("Remaining Attempts: " + attemptsLeft);
            }
            System.out.println();
        }

        System.out.println("Best Score: " + highestScore);

        if (hasPassed) {
            System.out.println("Final Result: MOCK TEST CLEARED");
            System.out.println("Message: Student passed on attempt " + attemptNo + ".");
        } else {
            System.out.println("Final Result: MOCK TEST NOT CLEARED");
            System.out.println("Message: Student could not pass in " + totalAttemptsAllowed + " attempts. Please prepare and retry.");
        }
    }
}
