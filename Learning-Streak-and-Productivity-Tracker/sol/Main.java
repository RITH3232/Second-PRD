public class Main {
    public static void main(String[] args) {

        int dayNo = 1;

        int fullDays = 0;
        int partialDays = 0;
        int missedDayCount = 0;
        int goodDays = 0;

        int problemsTotal = 0;
        double hoursTotal = 0;

        int streakNow = 0;
        int bestStreak = 0;

        while (dayNo <= 7) {

            boolean learning;
            boolean practice;
            boolean homework;
            int solved;
            double hours;

            if (dayNo == 1) {
                learning = true;
                practice = true;
                homework = true;
                solved = 6;
                hours = 2.5;
            } else if (dayNo == 2) {
                learning = true;
                practice = true;
                homework = true;
                solved = 5;
                hours = 2.0;
            } else if (dayNo == 3) {
                learning = true;
                practice = false;
                homework = false;
                solved = 4;
                hours = 2.0;
            } else if (dayNo == 4) {
                learning = true;
                practice = true;
                homework = true;
                solved = 6;
                hours = 2.5;
            } else if (dayNo == 5) {
                learning = false;
                practice = false;
                homework = false;
                solved = 0;
                hours = 0.0;
            } else if (dayNo == 6) {
                learning = true;
                practice = true;
                homework = false;
                solved = 4;
                hours = 2.0;
            } else {
                learning = true;
                practice = true;
                homework = true;
                solved = 8;
                hours = 3.0;
            }

            int doneCount = 0;
            if (learning) {
                doneCount++;
            }
            if (practice) {
                doneCount++;
            }
            if (homework) {
                doneCount++;
            }

            if (doneCount == 3) {
                fullDays++;
            } else if (doneCount >= 1) {
                partialDays++;
            } else {
                missedDayCount++;
            }

            boolean isProductive = solved >= 5 && hours >= 2;

            if (isProductive) {
                goodDays++;
                streakNow++;
                if (streakNow > bestStreak) {
                    bestStreak = streakNow;
                }
            } else {
                streakNow = 0;
            }

            problemsTotal += solved;
            hoursTotal += hours;

            dayNo++;
        }

        double avgHours = hoursTotal / 7;
        double completionPercentage = (double) fullDays / 7 * 100;

        String consistencyCategory;
        String motivationMessage;

        if (fullDays >= 6) {
            consistencyCategory = "Excellent";
            motivationMessage = "Great consistency! Keep up the good work.";
        } else if (fullDays >= 4) {
            consistencyCategory = "Good";
            motivationMessage = "Reduce missed days and continue building consistency.";
        } else if (fullDays >= 2) {
            consistencyCategory = "Developing";
            motivationMessage = "Try to complete more activities each day.";
        } else {
            consistencyCategory = "Needs Improvement";
            motivationMessage = "Focus on building a daily learning habit.";
        }

        System.out.println("WEEKLY LEARNING PRODUCTIVITY REPORT");
        System.out.println();
        System.out.println("Fully Completed Days: " + fullDays);
        System.out.println("Partially Completed Days: " + partialDays);
        System.out.println("Missed Days: " + missedDayCount);
        System.out.println("Productive Days: " + goodDays);
        System.out.println();
        System.out.println("Total Problems Solved: " + problemsTotal);
        System.out.println("Total Study Hours: " + hoursTotal);
        System.out.println("Average Study Hours: " + avgHours);
        System.out.printf("Completion Percentage: %.2f%%\n", completionPercentage);
        System.out.println();
        System.out.println("Longest Successful Streak: " + bestStreak + " Days");
        System.out.println();
        System.out.println("Consistency Category: " + consistencyCategory);
        System.out.println("Motivation Message:");
        System.out.println(motivationMessage);
    }
}
