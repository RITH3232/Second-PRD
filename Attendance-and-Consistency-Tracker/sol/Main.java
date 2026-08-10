public class Main {
    public static void main(String[] args) {

        double minAttendance = 75.0;

        int dayNumber = 1;
        int presentCount = 0;
        int absentCount = 0;
        int invalidCount = 0;

        while (dayNumber <= 10) {

            int attendanceValue;

            if (dayNumber == 1) {
                attendanceValue = 1;
            } else if (dayNumber == 2) {
                attendanceValue = 1;
            } else if (dayNumber == 3) {
                attendanceValue = 0;
            } else if (dayNumber == 4) {
                attendanceValue = 1;
            } else if (dayNumber == 5) {
                attendanceValue = 2;
            } else if (dayNumber == 6) {
                attendanceValue = 1;
            } else if (dayNumber == 7) {
                attendanceValue = 1;
            } else if (dayNumber == 8) {
                attendanceValue = 0;
            } else if (dayNumber == 9) {
                attendanceValue = 1;
            } else {
                attendanceValue = 1;
            }

            boolean isValid = attendanceValue == 0 || attendanceValue == 1;

            if (isValid) {
                if (attendanceValue == 1) {
                    presentCount++;
                } else {
                    absentCount++;
                }
            } else {
                invalidCount++;
            }

            dayNumber++;
        }

        int workingDays = presentCount + absentCount;

        double attendancePercentage = 0;
        if (workingDays != 0) {
            attendancePercentage = (double) presentCount / workingDays * 100;
        }

        boolean isEligible = attendancePercentage >= minAttendance;

        String consistencyStatus = isEligible ? "Good Attendance" : "Poor Attendance";

        System.out.println("ATTENDANCE REPORT");
        System.out.println();
        System.out.println("Total Working Days: " + workingDays);
        System.out.println("Present Days: " + presentCount);
        System.out.println("Absent Days: " + absentCount);
        System.out.printf("Attendance Percentage: %.1f%%\n", attendancePercentage);
        System.out.println();
        System.out.println("Required Attendance: " + minAttendance + "%");
        System.out.println("Eligibility Status: " + (isEligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("Invalid Attendance Entries: " + invalidCount);
        System.out.println("Consistency Status: " + consistencyStatus);
    }
}
