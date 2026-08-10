public class Main {
    public static void main(String[] args) {

        String studentName = "Rahul";
        int passMark = 35;

        int subject = 1;
        int totalMarks = 0;
        int passedCount = 0;
        int failedCount = 0;

        while (subject <= 5) {

            int marks;

            if (subject == 1) {
                marks = 70;
            } else if (subject == 2) {
                marks = 75;
            } else if (subject == 3) {
                marks = 80;
            } else if (subject == 4) {
                marks = 68;
            } else {
                marks = 77;
            }

            totalMarks = totalMarks + marks;

            if (marks >= passMark) {
                passedCount++;
            } else {
                failedCount++;
            }

            subject++;
        }

        double average = totalMarks / 5.0;
        double percentage = (double) totalMarks / 500 * 100;

        boolean overallPass = failedCount == 0;

        String grade;
        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "Needs Improvement";
        }

        String eligibility = overallPass ? "Eligible" : "Not Eligible";
        String finalMessage = overallPass ? "Student can proceed to the next level." : "Student needs to clear failed subjects first.";

        System.out.println("STUDENT MARKS REPORT");
        System.out.println();
        System.out.println("Student Name: " + studentName);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Marks: " + average);
        System.out.printf("Percentage: %.1f%%\n", percentage);
        System.out.println();
        System.out.println("Passed Subjects: " + passedCount);
        System.out.println("Failed Subjects: " + failedCount);
        System.out.println();
        System.out.println("Overall Result: " + (overallPass ? "PASS" : "FAIL"));
        System.out.println("Grade: " + grade);
        System.out.println("Next-Level Eligibility: " + eligibility);
        System.out.println("Message: " + finalMessage);
    }
}
