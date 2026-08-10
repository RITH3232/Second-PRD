public class Main {
    public static void main(String[] args) {

        int student = 1;

        while (student <= 2) {

            String name;
            int interestCategory;
            int programmingConfidence;
            int logicalAbility;
            String careerGoal;
            String preparationLevel;

            if (student == 1) {
                name = "Naveen";
                interestCategory = 1;
                programmingConfidence = 70;
                logicalAbility = 65;
                careerGoal = "Backend Developer";
                preparationLevel = "Beginner";
            } else {
                name = "Priya";
                interestCategory = 2;
                programmingConfidence = 45;
                logicalAbility = 50;
                careerGoal = "Data Analyst";
                preparationLevel = "Beginner";
            }

            String interestName;
            String learningPath;

            switch (interestCategory) {
                case 1:
                    interestName = "Software Development";
                    learningPath = "Programming Fundamentals and Java Development";
                    break;
                case 2:
                    interestName = "Data and Analytics";
                    learningPath = "Statistics and Data Analysis Basics";
                    break;
                case 3:
                    interestName = "Testing";
                    learningPath = "Manual and Automation Testing Basics";
                    break;
                case 4:
                    interestName = "Web Development";
                    learningPath = "HTML, CSS and Web Fundamentals";
                    break;
                default:
                    interestName = "Unknown";
                    learningPath = "General Foundation Course";
                    break;
            }

            boolean isReady = programmingConfidence >= 60 && logicalAbility >= 60;

            String readinessStatus;
            int studyTarget;
            String foundationRequired;
            String finalRecommendation;

            if (isReady) {
                readinessStatus = "Ready to Begin";
                studyTarget = 3;
                foundationRequired = "No";
                finalRecommendation = "Begin the learning path and practise consistently.";
            } else {
                readinessStatus = "Needs Foundation Building";
                studyTarget = 2;
                foundationRequired = "Yes";
                learningPath = "Foundation Building in " + interestName;
                finalRecommendation = "Revise the basics before starting the learning path.";
            }

            System.out.println("COURSE SELECTION REPORT");
            System.out.println();
            System.out.println("Student Name: " + name);
            System.out.println("Selected Interest: " + interestName);
            System.out.println("Career Goal: " + careerGoal);
            System.out.println();
            System.out.println("Readiness Status: " + readinessStatus);
            System.out.println("Recommended Learning Path: " + learningPath);
            System.out.println("Suggested Daily Study Time: " + studyTarget + " Hours");
            System.out.println("Foundation Revision Required: " + foundationRequired);
            System.out.println();
            System.out.println("Final Recommendation:");
            System.out.println(finalRecommendation);

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            student++;
        }
    }
}
