public class Main {
    public static void main(String[] args) {

        double targetHours = 3;

        int dayNum = 1;
        double hoursSum = 0;
        int successDays = 0;
        int belowDays = 0;
        double maxHours = 0;

        while (dayNum <= 7) {

            double studyHours;

            if (dayNum == 1) {
                studyHours = 3;
            } else if (dayNum == 2) {
                studyHours = 4;
            } else if (dayNum == 3) {
                studyHours = 2;
            } else if (dayNum == 4) {
                studyHours = 3;
            } else if (dayNum == 5) {
                studyHours = 3;
            } else if (dayNum == 6) {
                studyHours = 4;
            } else {
                studyHours = 2;
            }

            hoursSum += studyHours;

            if (studyHours >= targetHours) {
                successDays++;
            } else {
                belowDays++;
            }

            if (studyHours > maxHours) {
                maxHours = studyHours;
            }

            dayNum++;
        }

        double avgHours = hoursSum / 7;

        String consistencyStatus;
        if (successDays >= 6) {
            consistencyStatus = "Excellent";
        } else if (successDays >= 4) {
            consistencyStatus = "Good";
        } else if (successDays >= 2) {
            consistencyStatus = "Developing";
        } else {
            consistencyStatus = "Needs Improvement";
        }

        String finalMessage = belowDays == 0
                ? "Great consistency! Keep it up."
                : "Improve the low-study days and maintain consistency.";

        System.out.println("WEEKLY STUDY REPORT");
        System.out.println();
        System.out.println("Total Study Hours: " + hoursSum);
        System.out.println("Average Study Hours: " + avgHours);
        System.out.println("Highest Study Hours: " + maxHours);
        System.out.println();
        System.out.println("Days Meeting Target: " + successDays);
        System.out.println("Days Below Target: " + belowDays);
        System.out.println();
        System.out.println("Consistency Status: " + consistencyStatus);
        System.out.println("Message: " + finalMessage);
    }
}
