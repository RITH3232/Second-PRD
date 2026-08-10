public class Main {
    public static void main(String[] args) {

        double requiredAttendance = 75.0;

        int day = 1;
        int presentDays = 0;
        int absentDays = 0;
        int invalidEntries = 0;

        while (day <= 10) {

            int value;

            // 1 = present, 0 = absent, anything else is an invalid entry
            if (day == 1) {
                value = 1;
            } else if (day == 2) {
                value = 1;
            } else if (day == 3) {
                value = 0;
            } else if (day == 4) {
                value = 1;
            } else if (day == 5) {
                value = 2;
            } else if (day == 6) {
                value = 1;
            } else if (day == 7) {
                value = 1;
            } else if (day == 8) {
                value = 0;
            } else if (day == 9) {
                value = 1;
            } else {
                value = 1;
            }

            if (value == 1) {
                presentDays++;
            } else if (value == 0) {
                absentDays++;
            } else {
                invalidEntries++;
            }

            day++;
        }

        int totalWorkingDays = presentDays + absentDays;

        double attendancePercent = 0;
        if (totalWorkingDays != 0) {
            attendancePercent = (double) presentDays / totalWorkingDays * 100;
        }

        boolean eligible = attendancePercent >= requiredAttendance;

        String consistency = eligible ? "Good Attendance" : "Poor Attendance";

        System.out.println("ATTENDANCE REPORT");
        System.out.println();
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance Percentage: %.1f%%\n", attendancePercent);
        System.out.println();
        System.out.println("Required Attendance: " + requiredAttendance + "%");
        System.out.println("Eligibility Status: " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("Invalid Attendance Entries: " + invalidEntries);
        System.out.println("Consistency Status: " + consistency);
    }
}
