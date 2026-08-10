public class Main {
    public static void main(String[] args) {

        int dayCount = 1;

        int sumAttempted = 0;
        int sumSolved = 0;
        double sumHours = 0;

        int goodDays = 0;
        int badDays = 0;

        while (dayCount <= 7) {

            int problemsAttempted;
            int problemsSolved;
            double practiceHours;

            if (dayCount == 1) {
                problemsAttempted = 8;
                problemsSolved = 6;
                practiceHours = 2.5;
            } else if (dayCount == 2) {
                problemsAttempted = 7;
                problemsSolved = 5;
                practiceHours = 2.0;
            } else if (dayCount == 3) {
                problemsAttempted = 6;
                problemsSolved = 4;
                practiceHours = 1.5;
            } else if (dayCount == 4) {
                problemsAttempted = 8;
                problemsSolved = 6;
                practiceHours = 2.5;
            } else if (dayCount == 5) {
                problemsAttempted = 7;
                problemsSolved = 5;
                practiceHours = 2.0;
            } else if (dayCount == 6) {
                problemsAttempted = 7;
                problemsSolved = 6;
                practiceHours = 2.5;
            } else {
                problemsAttempted = 7;
                problemsSolved = 5;
                practiceHours = 2.5;
            }

            sumAttempted += problemsAttempted;
            sumSolved += problemsSolved;
            sumHours += practiceHours;

            boolean isProductiveDay = problemsSolved >= 5 && practiceHours >= 2;

            if (isProductiveDay) {
                goodDays++;
            } else {
                badDays++;
            }

            dayCount++;
        }

        double successPercentage = 0;
        if (sumAttempted != 0) {
            successPercentage = (double) sumSolved / sumAttempted * 100;
        }

        double avgSolved = sumSolved / 7.0;
        int cutValue = (int) (avgSolved * 100);
        double avgSolvedFinal = cutValue / 100.0;

        String weeklyTargetStatus = sumSolved >= 35 ? "Achieved" : "Not Achieved";

        String consistencyStatus;
        if (goodDays == 7) {
            consistencyStatus = "Excellent";
        } else if (goodDays >= 5) {
            consistencyStatus = "Good";
        } else if (goodDays >= 3) {
            consistencyStatus = "Average";
        } else {
            consistencyStatus = "Needs Improvement";
        }

        System.out.println("WEEKLY CODING PRACTICE REPORT");
        System.out.println();
        System.out.println("Total Problems Attempted: " + sumAttempted);
        System.out.println("Total Problems Solved: " + sumSolved);
        System.out.printf("Success Percentage: %.1f%%\n", successPercentage);
        System.out.println("Total Practice Hours: " + sumHours);
        System.out.println("Average Problems Solved Per Day: " + avgSolvedFinal);
        System.out.println();
        System.out.println("Productive Days: " + goodDays);
        System.out.println("Non-Productive Days: " + badDays);
        System.out.println();
        System.out.println("Weekly Target: " + weeklyTargetStatus);
        System.out.println("Consistency Status: " + consistencyStatus);
    }
}
