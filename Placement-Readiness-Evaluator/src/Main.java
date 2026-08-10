public class Main {
    public static void main(String[] args) {

        int student = 1;

        while (student <= 2) {

            String name;
            double academicPercent;
            double attendancePercent;
            int backlogs;
            boolean projectDone;
            int communicationScore;
            int aptitudeScore;

            // change values based on which student we are checking
            if (student == 1) {
                name = "Ananya";
                academicPercent = 72.5;
                attendancePercent = 81;
                backlogs = 0;
                projectDone = true;
                communicationScore = 68;
                aptitudeScore = 74;
            } else {
                name = "Kiran";
                academicPercent = 65;
                attendancePercent = 65;
                backlogs = 0;
                projectDone = false;
                communicationScore = 65;
                aptitudeScore = 55;
            }

            boolean academicOk = academicPercent >= 60;
            boolean attendanceOk = attendancePercent >= 75;
            boolean backlogOk = backlogs == 0;
            boolean commOk = communicationScore >= 60;
            boolean aptitudeOk = aptitudeScore >= 60;

            String academicStatus = academicOk ? "Eligible" : "Not Eligible";
            String attendanceStatus = attendanceOk ? "Eligible" : "Not Eligible";
            String backlogStatus = backlogOk ? "Eligible" : "Not Eligible";
            String projectStatus = projectDone ? "Completed" : "Not Completed";
            String commStatus = commOk ? "Eligible" : "Needs Improvement";
            String aptitudeStatus = aptitudeOk ? "Eligible" : "Needs Improvement";

            boolean placementReady = academicOk && attendanceOk && backlogOk && projectDone && commOk && aptitudeOk;

            System.out.println("PLACEMENT READINESS REPORT");
            System.out.println();
            System.out.println("Student Name: " + name);
            System.out.println("Academic Status: " + academicStatus);
            System.out.println("Attendance Status: " + attendanceStatus);
            System.out.println("Backlog Status: " + backlogStatus);
            System.out.println("Project Status: " + projectStatus);
            System.out.println("Communication Status: " + commStatus);
            System.out.println("Aptitude Status: " + aptitudeStatus);
            System.out.println();

            if (placementReady) {
                System.out.println("Final Result: PLACEMENT READY");
                System.out.println("Message: All placement requirements are satisfied.");
            } else {
                System.out.println("Final Result: NOT PLACEMENT READY");
                System.out.println();
                System.out.println("Areas to Improve:");
                if (!academicOk) {
                    System.out.println("Academic Percentage");
                }
                if (!attendanceOk) {
                    System.out.println("Attendance");
                }
                if (!backlogOk) {
                    System.out.println("Backlogs");
                }
                if (!projectDone) {
                    System.out.println("Project Completion");
                }
                if (!commOk) {
                    System.out.println("Communication Score");
                }
                if (!aptitudeOk) {
                    System.out.println("Aptitude Score");
                }
            }

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            student++;
        }
    }
}
