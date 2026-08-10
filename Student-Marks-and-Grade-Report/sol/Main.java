public class Main {
    public static void main(String[] args) {

        String name = "Rahul";
        int passingMark = 35;

        int subjectCount = 1;
        int marksTotal = 0;
        int subjectsPassed = 0;
        int subjectsFailed = 0;

        while (subjectCount <= 5) {

            int subjectMarks;

            if (subjectCount == 1) {
                subjectMarks = 70;
            } else if (subjectCount == 2) {
                subjectMarks = 75;
            } else if (subjectCount == 3) {
                subjectMarks = 80;
            } else if (subjectCount == 4) {
                subjectMarks = 68;
            } else {
                subjectMarks = 77;
            }

            marksTotal += subjectMarks;

            if (subjectMarks >= passingMark) {
                subjectsPassed++;
            } else {
                subjectsFailed++;
            }

            subjectCount++;
        }

        double averageMarks = marksTotal / 5.0;
        double totalPercentage = (double) marksTotal / 500 * 100;

        boolean isPass = subjectsFailed == 0;

        String grade;
        if (totalPercentage >= 90) {
            grade = "A+";
        } else if (totalPercentage >= 80) {
            grade = "A";
        } else if (totalPercentage >= 70) {
            grade = "B";
        } else if (totalPercentage >= 60) {
            grade = "C";
        } else if (totalPercentage >= 50) {
            grade = "D";
        } else {
            grade = "Needs Improvement";
        }

        String nextLevelEligibility = isPass ? "Eligible" : "Not Eligible";
        String finalMessage = isPass ? "Student can proceed to the next level." : "Student needs to clear failed subjects first.";

        System.out.println("STUDENT MARKS REPORT");
        System.out.println();
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + marksTotal);
        System.out.println("Average Marks: " + averageMarks);
        System.out.printf("Percentage: %.1f%%\n", totalPercentage);
        System.out.println();
        System.out.println("Passed Subjects: " + subjectsPassed);
        System.out.println("Failed Subjects: " + subjectsFailed);
        System.out.println();
        System.out.println("Overall Result: " + (isPass ? "PASS" : "FAIL"));
        System.out.println("Grade: " + grade);
        System.out.println("Next-Level Eligibility: " + nextLevelEligibility);
        System.out.println("Message: " + finalMessage);
    }
}
