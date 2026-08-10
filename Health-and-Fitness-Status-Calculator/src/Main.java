public class Main {
    public static void main(String[] args) {

        int person = 1;

        while (person <= 2) {

            String name;
            double height;
            double weight;
            int age;
            double activityHours;
            double waterIntake;
            double sleepHours;

            if (person == 1) {
                name = "Meera";
                height = 1.65;
                weight = 60;
                age = 24;
                activityHours = 1.5;
                waterIntake = 2.5;
                sleepHours = 8;
            } else {
                name = "Rahul";
                height = 1.70;
                weight = 85;
                age = 27;
                activityHours = 0.5;
                waterIntake = 1.5;
                sleepHours = 6;
            }

            double bmi = weight / (height * height);
            // round to 2 decimals
            double bmiRounded = Math.round(bmi * 100) / 100.0;

            String bmiCategory;
            if (bmiRounded < 18.5) {
                bmiCategory = "Underweight";
            } else if (bmiRounded < 25) {
                bmiCategory = "Normal";
            } else if (bmiRounded < 30) {
                bmiCategory = "Overweight";
            } else {
                bmiCategory = "Obese";
            }

            boolean activityGood = activityHours >= 1;
            boolean waterGood = waterIntake >= 2;
            boolean sleepGood = sleepHours >= 7 && sleepHours <= 9;

            String activityStatus = activityGood ? "Good" : "Needs Improvement";
            String waterStatus = waterGood ? "Good" : "Needs Improvement";
            String sleepStatus = sleepGood ? "Healthy" : "Not Healthy";

            boolean overallHealthy = bmiCategory.equals("Normal") && activityGood && waterGood && sleepGood;

            System.out.println("HEALTH AND FITNESS REPORT");
            System.out.println();
            System.out.println("Name: " + name);
            System.out.println("BMI: " + bmiRounded);
            System.out.println("BMI Category: " + bmiCategory);
            System.out.println();
            System.out.println("Activity Status: " + activityStatus);
            System.out.println("Water Intake Status: " + waterStatus);
            System.out.println("Sleep Status: " + sleepStatus);
            System.out.println();

            if (overallHealthy) {
                System.out.println("Overall Fitness Status: HEALTHY");
                System.out.println("Message: Continue maintaining the same routine.");
            } else {
                System.out.println("Overall Fitness Status: NEEDS IMPROVEMENT");
                System.out.println("Message: Work on activity, water intake and sleep to improve fitness.");
            }

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            person++;
        }
    }
}
