public class Main {
    public static void main(String[] args) {

        double dailyTarget = 3;

        int day = 1;
        double totalHours = 0;
        int daysMeetingTarget = 0;
        int daysBelowTarget = 0;
        double highestHours = 0;

        while (day <= 7) {

            double hours;

            if (day == 1) {
                hours = 3;
            } else if (day == 2) {
                hours = 4;
            } else if (day == 3) {
                hours = 2;
            } else if (day == 4) {
                hours = 3;
            } else if (day == 5) {
                hours = 3;
            } else if (day == 6) {
                hours = 4;
            } else {
                hours = 2;
            }

            totalHours = totalHours + hours;

            if (hours >= dailyTarget) {
                daysMeetingTarget++;
            } else {
                daysBelowTarget++;
            }

            if (hours > highestHours) {
                highestHours = hours;
            }

            day++;
        }

        double averageHours = totalHours / 7;

        String consistency;
        if (daysMeetingTarget >= 6) {
            consistency = "Excellent";
        } else if (daysMeetingTarget >= 4) {
            consistency = "Good";
        } else if (daysMeetingTarget >= 2) {
            consistency = "Developing";
        } else {
            consistency = "Needs Improvement";
        }

        String message = daysBelowTarget == 0
                ? "Great consistency! Keep it up."
                : "Improve the low-study days and maintain consistency.";

        System.out.println("WEEKLY STUDY REPORT");
        System.out.println();
        System.out.println("Total Study Hours: " + totalHours);
        System.out.println("Average Study Hours: " + averageHours);
        System.out.println("Highest Study Hours: " + highestHours);
        System.out.println();
        System.out.println("Days Meeting Target: " + daysMeetingTarget);
        System.out.println("Days Below Target: " + daysBelowTarget);
        System.out.println();
        System.out.println("Consistency Status: " + consistency);
        System.out.println("Message: " + message);
    }
}
