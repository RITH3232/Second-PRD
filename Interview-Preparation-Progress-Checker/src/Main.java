public class Main {
    public static void main(String[] args) {

        int student = 1;

        while (student <= 2) {

            String name;
            int programmingScore;
            int aptitudeScore;
            int communicationScore;
            boolean resumeDone;
            boolean mockInterviewDone;
            boolean projectDone;

            if (student == 1) {
                name = "Naveen";
                programmingScore = 85;
                aptitudeScore = 75;
                communicationScore = 76;
                resumeDone = true;
                mockInterviewDone = true;
                projectDone = true;
            } else {
                name = "Divya";
                programmingScore = 55;
                aptitudeScore = 58;
                communicationScore = 62;
                resumeDone = true;
                mockInterviewDone = false;
                projectDone = false;
            }

            boolean programmingOk = programmingScore >= 65;
            boolean aptitudeOk = aptitudeScore >= 60;
            boolean commOk = communicationScore >= 60;

            String programmingStatus = programmingOk ? "Ready" : "Not Ready";
            String aptitudeStatus = aptitudeOk ? "Ready" : "Not Ready";
            String commStatus = commOk ? "Ready" : "Not Ready";
            String resumeStatus = resumeDone ? "Completed" : "Not Completed";
            String mockStatus = mockInterviewDone ? "Completed" : "Not Completed";
            String projectStatus = projectDone ? "Completed" : "Not Completed";

            double overallPercent = (programmingScore + aptitudeScore + communicationScore) / 3.0;

            boolean interviewReady = programmingOk && aptitudeOk && commOk
                    && resumeDone && mockInterviewDone && projectDone;

            System.out.println("INTERVIEW PREPARATION REPORT");
            System.out.println();
            System.out.println("Student Name: " + name);
            System.out.println("Programming Status: " + programmingStatus);
            System.out.println("Aptitude Status: " + aptitudeStatus);
            System.out.println("Communication Status: " + commStatus);
            System.out.println("Resume Status: " + resumeStatus);
            System.out.println("Mock Interview Status: " + mockStatus);
            System.out.println("Project Status: " + projectStatus);
            System.out.println();
            System.out.printf("Overall Preparation Percentage: %.2f%%\n", overallPercent);

            if (interviewReady) {
                System.out.println("Final Result: INTERVIEW READY");
                System.out.println("Recommended Action: Start applying and continue mock practice.");
            } else {
                System.out.println("Final Result: NOT INTERVIEW READY");
                System.out.println();
                System.out.println("Weak Areas:");
                if (!programmingOk) {
                    System.out.println("Programming");
                }
                if (!aptitudeOk) {
                    System.out.println("Aptitude");
                }
                if (!commOk) {
                    System.out.println("Communication");
                }
                if (!resumeDone) {
                    System.out.println("Resume");
                }
                if (!mockInterviewDone) {
                    System.out.println("Mock Interview");
                }
                if (!projectDone) {
                    System.out.println("Project");
                }
                System.out.println("Recommended Action: Focus on weak areas before applying.");
            }

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            student++;
        }
    }
}
