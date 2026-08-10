public class Main {
    public static void main(String[] args) {

        int day = 1;

        int totalAttempted = 0;
        int totalSolved = 0;
        double totalHours = 0;

        int productiveDays = 0;
        int nonProductiveDays = 0;

        while (day <= 7) {

            int attempted;
            int solved;
            double hours;

            if (day == 1) {
                attempted = 8;
                solved = 6;
                hours = 2.5;
            } else if (day == 2) {
                attempted = 7;
                solved = 5;
                hours = 2.0;
            } else if (day == 3) {
                attempted = 6;
                solved = 4;
                hours = 1.5;
            } else if (day == 4) {
                attempted = 8;
                solved = 6;
                hours = 2.5;
            } else if (day == 5) {
                attempted = 7;
                solved = 5;
                hours = 2.0;
            } else if (day == 6) {
                attempted = 7;
                solved = 6;
                hours = 2.5;
            } else {
                attempted = 7;
                solved = 5;
                hours = 2.5;
            }

            totalAttempted = totalAttempted + attempted;
            totalSolved = totalSolved + solved;
            totalHours = totalHours + hours;

            boolean productive = solved >= 5 && hours >= 2;

            if (productive) {
                productiveDays++;
            } else {
                nonProductiveDays++;
            }

            day++;
        }

        double successPercent = 0;
        if (totalAttempted != 0) {
            successPercent = (double) totalSolved / totalAttempted * 100;
        }

        double average = totalSolved / 7.0;
        // trim it to 2 decimal places like our teacher showed
        int trimmed = (int) (average * 100);
        double averageSolved = trimmed / 100.0;

        String targetStatus = totalSolved >= 35 ? "Achieved" : "Not Achieved";

        String consistency;
        if (productiveDays == 7) {
            consistency = "Excellent";
        } else if (productiveDays >= 5) {
            consistency = "Good";
        } else if (productiveDays >= 3) {
            consistency = "Average";
        } else {
            consistency = "Needs Improvement";
        }

        System.out.println("WEEKLY CODING PRACTICE REPORT");
        System.out.println();
        System.out.println("Total Problems Attempted: " + totalAttempted);
        System.out.println("Total Problems Solved: " + totalSolved);
        System.out.printf("Success Percentage: %.1f%%\n", successPercent);
        System.out.println("Total Practice Hours: " + totalHours);
        System.out.println("Average Problems Solved Per Day: " + averageSolved);
        System.out.println();
        System.out.println("Productive Days: " + productiveDays);
        System.out.println("Non-Productive Days: " + nonProductiveDays);
        System.out.println();
        System.out.println("Weekly Target: " + targetStatus);
        System.out.println("Consistency Status: " + consistency);
    }
}
