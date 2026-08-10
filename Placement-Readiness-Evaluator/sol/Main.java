public class Main {
    public static void main(String[] args) {

        int i = 1;

        while (i <= 2) {

            String studentName;
            double academic;
            double attendance;
            int backlogCount;
            boolean isProjectCompleted;
            int commScore;
            int aptiScore;

            if (i == 1) {
                studentName = "Ananya";
                academic = 72.5;
                attendance = 81;
                backlogCount = 0;
                isProjectCompleted = true;
                commScore = 68;
                aptiScore = 74;
            } else {
                studentName = "Kiran";
                academic = 65;
                attendance = 65;
                backlogCount = 0;
                isProjectCompleted = false;
                commScore = 65;
                aptiScore = 55;
            }

            boolean academicEligible = academic >= 60;
            boolean attendanceEligible = attendance >= 75;
            boolean backlogEligible = backlogCount == 0;
            boolean commEligible = commScore >= 60;
            boolean aptiEligible = aptiScore >= 60;

            String academicStatus = academicEligible ? "Eligible" : "Not Eligible";
            String attendanceStatus = attendanceEligible ? "Eligible" : "Not Eligible";
            String backlogStatus = backlogEligible ? "Eligible" : "Not Eligible";
            String projectStatus = isProjectCompleted ? "Completed" : "Not Completed";
            String commStatus = commEligible ? "Eligible" : "Needs Improvement";
            String aptiStatus = aptiEligible ? "Eligible" : "Needs Improvement";

            // student is ready only if every single rule passes
            boolean isReady = academicEligible && attendanceEligible && backlogEligible
                    && isProjectCompleted && commEligible && aptiEligible;

            System.out.println("PLACEMENT READINESS REPORT");
            System.out.println();
            System.out.println("Student Name: " + studentName);
            System.out.println("Academic Status: " + academicStatus);
            System.out.println("Attendance Status: " + attendanceStatus);
            System.out.println("Backlog Status: " + backlogStatus);
            System.out.println("Project Status: " + projectStatus);
            System.out.println("Communication Status: " + commStatus);
            System.out.println("Aptitude Status: " + aptiStatus);
            System.out.println();

            if (isReady) {
                System.out.println("Final Result: PLACEMENT READY");
                System.out.println("Message: All placement requirements are satisfied.");
            } else {
                System.out.println("Final Result: NOT PLACEMENT READY");
                System.out.println();
                System.out.println("Areas to Improve:");
                if (!academicEligible) {
                    System.out.println("Academic Percentage");
                }
                if (!attendanceEligible) {
                    System.out.println("Attendance");
                }
                if (!backlogEligible) {
                    System.out.println("Backlogs");
                }
                if (!isProjectCompleted) {
                    System.out.println("Project Completion");
                }
                if (!commEligible) {
                    System.out.println("Communication Score");
                }
                if (!aptiEligible) {
                    System.out.println("Aptitude Score");
                }
            }

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            i++;
        }
    }
}
