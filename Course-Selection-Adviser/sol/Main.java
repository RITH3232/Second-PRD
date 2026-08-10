public class Main {
    public static void main(String[] args) {

        int i = 1;

        while (i <= 2) {

            String studentName;
            int interest;
            int progConfidence;
            int logicAbility;
            String goal;
            String prepLevel;

            if (i == 1) {
                studentName = "Naveen";
                interest = 1;
                progConfidence = 70;
                logicAbility = 65;
                goal = "Backend Developer";
                prepLevel = "Beginner";
            } else {
                studentName = "Priya";
                interest = 2;
                progConfidence = 45;
                logicAbility = 50;
                goal = "Data Analyst";
                prepLevel = "Beginner";
            }

            String interestName;
            String recommendedPath;

            switch (interest) {
                case 1:
                    interestName = "Software Development";
                    recommendedPath = "Programming Fundamentals and Java Development";
                    break;
                case 2:
                    interestName = "Data and Analytics";
                    recommendedPath = "Statistics and Data Analysis Basics";
                    break;
                case 3:
                    interestName = "Testing";
                    recommendedPath = "Manual and Automation Testing Basics";
                    break;
                case 4:
                    interestName = "Web Development";
                    recommendedPath = "HTML, CSS and Web Fundamentals";
                    break;
                default:
                    interestName = "Unknown";
                    recommendedPath = "General Foundation Course";
                    break;
            }

            boolean readyToBegin = progConfidence >= 60 && logicAbility >= 60;

            String readinessStatus;
            int studyTargetHours;
            String needsFoundation;
            String recommendation;

            if (readyToBegin) {
                readinessStatus = "Ready to Begin";
                studyTargetHours = 3;
                needsFoundation = "No";
                recommendation = "Begin the learning path and practise consistently.";
            } else {
                readinessStatus = "Needs Foundation Building";
                studyTargetHours = 2;
                needsFoundation = "Yes";
                recommendedPath = "Foundation Building in " + interestName;
                recommendation = "Revise the basics before starting the learning path.";
            }

            System.out.println("COURSE SELECTION REPORT");
            System.out.println();
            System.out.println("Student Name: " + studentName);
            System.out.println("Selected Interest: " + interestName);
            System.out.println("Career Goal: " + goal);
            System.out.println();
            System.out.println("Readiness Status: " + readinessStatus);
            System.out.println("Recommended Learning Path: " + recommendedPath);
            System.out.println("Suggested Daily Study Time: " + studyTargetHours + " Hours");
            System.out.println("Foundation Revision Required: " + needsFoundation);
            System.out.println();
            System.out.println("Final Recommendation:");
            System.out.println(recommendation);

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            i++;
        }
    }
}
