public class Main {
    public static void main(String[] args) {

        int day = 1;

        int fullyCompletedDays = 0;
        int partiallyCompletedDays = 0;
        int missedDays = 0;
        int productiveDays = 0;

        int totalProblems = 0;
        double totalHours = 0;

        int currentStreak = 0;
        int longestStreak = 0;

        while (day <= 7) {

            boolean learningDone;
            boolean practiceDone;
            boolean homeworkDone;
            int problemsSolved;
            double studyHours;

            if (day == 1) {
                learningDone = true;
                practiceDone = true;
                homeworkDone = true;
                problemsSolved = 6;
                studyHours = 2.5;
            } else if (day == 2) {
                learningDone = true;
                practiceDone = true;
                homeworkDone = true;
                problemsSolved = 5;
                studyHours = 2.0;
            } else if (day == 3) {
                learningDone = true;
                practiceDone = false;
                homeworkDone = false;
                problemsSolved = 4;
                studyHours = 2.0;
            } else if (day == 4) {
                learningDone = true;
                practiceDone = true;
                homeworkDone = true;
                problemsSolved = 6;
                studyHours = 2.5;
            } else if (day == 5) {
                learningDone = false;
                practiceDone = false;
                homeworkDone = false;
                problemsSolved = 0;
                studyHours = 0.0;
            } else if (day == 6) {
                learningDone = true;
                practiceDone = true;
                homeworkDone = false;
                problemsSolved = 4;
                studyHours = 2.0;
            } else {
                learningDone = true;
                practiceDone = true;
                homeworkDone = true;
                problemsSolved = 8;
                studyHours = 3.0;
            }

            int activitiesDone = 0;
            if (learningDone) {
                activitiesDone++;
            }
            if (practiceDone) {
                activitiesDone++;
            }
            if (homeworkDone) {
                activitiesDone++;
            }

            if (activitiesDone == 3) {
                fullyCompletedDays++;
            } else if (activitiesDone >= 1) {
                partiallyCompletedDays++;
            } else {
                missedDays++;
            }

            boolean productive = problemsSolved >= 5 && studyHours >= 2;

            if (productive) {
                productiveDays++;
                currentStreak++;
                if (currentStreak > longestStreak) {
                    longestStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
            }

            totalProblems = totalProblems + problemsSolved;
            totalHours = totalHours + studyHours;

            day++;
        }

        double averageHours = totalHours / 7;
        double completionPercent = (double) fullyCompletedDays / 7 * 100;

        String consistencyCategory;
        String motivationMessage;

        if (fullyCompletedDays >= 6) {
            consistencyCategory = "Excellent";
            motivationMessage = "Great consistency! Keep up the good work.";
        } else if (fullyCompletedDays >= 4) {
            consistencyCategory = "Good";
            motivationMessage = "Reduce missed days and continue building consistency.";
        } else if (fullyCompletedDays >= 2) {
            consistencyCategory = "Developing";
            motivationMessage = "Try to complete more activities each day.";
        } else {
            consistencyCategory = "Needs Improvement";
            motivationMessage = "Focus on building a daily learning habit.";
        }

        System.out.println("WEEKLY LEARNING PRODUCTIVITY REPORT");
        System.out.println();
        System.out.println("Fully Completed Days: " + fullyCompletedDays);
        System.out.println("Partially Completed Days: " + partiallyCompletedDays);
        System.out.println("Missed Days: " + missedDays);
        System.out.println("Productive Days: " + productiveDays);
        System.out.println();
        System.out.println("Total Problems Solved: " + totalProblems);
        System.out.println("Total Study Hours: " + totalHours);
        System.out.println("Average Study Hours: " + averageHours);
        System.out.printf("Completion Percentage: %.2f%%\n", completionPercent);
        System.out.println();
        System.out.println("Longest Successful Streak: " + longestStreak + " Days");
        System.out.println();
        System.out.println("Consistency Category: " + consistencyCategory);
        System.out.println("Motivation Message:");
        System.out.println(motivationMessage);
    }
}
