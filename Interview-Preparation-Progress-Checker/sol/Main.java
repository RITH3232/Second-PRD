public class Main {
    public static void main(String[] args) {

        int i = 1;

        while (i <= 2) {

            String studentName;
            int progScore;
            int aptScore;
            int commScore;
            boolean isResumeDone;
            boolean isMockDone;
            boolean isProjectDone;

            if (i == 1) {
                studentName = "Naveen";
                progScore = 85;
                aptScore = 75;
                commScore = 76;
                isResumeDone = true;
                isMockDone = true;
                isProjectDone = true;
            } else {
                studentName = "Divya";
                progScore = 55;
                aptScore = 58;
                commScore = 62;
                isResumeDone = true;
                isMockDone = false;
                isProjectDone = false;
            }

            boolean progReady = progScore >= 65;
            boolean aptReady = aptScore >= 60;
            boolean commReady = commScore >= 60;

            String progStatus = progReady ? "Ready" : "Not Ready";
            String aptStatus = aptReady ? "Ready" : "Not Ready";
            String commStatus = commReady ? "Ready" : "Not Ready";
            String resumeStatus = isResumeDone ? "Completed" : "Not Completed";
            String mockStatus = isMockDone ? "Completed" : "Not Completed";
            String projectStatus = isProjectDone ? "Completed" : "Not Completed";

            double preparationPercentage = (progScore + aptScore + commScore) / 3.0;

            boolean readyForInterview = progReady && aptReady && commReady
                    && isResumeDone && isMockDone && isProjectDone;

            System.out.println("INTERVIEW PREPARATION REPORT");
            System.out.println();
            System.out.println("Student Name: " + studentName);
            System.out.println("Programming Status: " + progStatus);
            System.out.println("Aptitude Status: " + aptStatus);
            System.out.println("Communication Status: " + commStatus);
            System.out.println("Resume Status: " + resumeStatus);
            System.out.println("Mock Interview Status: " + mockStatus);
            System.out.println("Project Status: " + projectStatus);
            System.out.println();
            System.out.printf("Overall Preparation Percentage: %.2f%%\n", preparationPercentage);

            if (readyForInterview) {
                System.out.println("Final Result: INTERVIEW READY");
                System.out.println("Recommended Action: Start applying and continue mock practice.");
            } else {
                System.out.println("Final Result: NOT INTERVIEW READY");
                System.out.println();
                System.out.println("Weak Areas:");
                if (!progReady) {
                    System.out.println("Programming");
                }
                if (!aptReady) {
                    System.out.println("Aptitude");
                }
                if (!commReady) {
                    System.out.println("Communication");
                }
                if (!isResumeDone) {
                    System.out.println("Resume");
                }
                if (!isMockDone) {
                    System.out.println("Mock Interview");
                }
                if (!isProjectDone) {
                    System.out.println("Project");
                }
                System.out.println("Recommended Action: Focus on weak areas before applying.");
            }

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            i++;
        }
    }
}
