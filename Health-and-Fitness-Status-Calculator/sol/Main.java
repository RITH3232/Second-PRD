public class Main {
    public static void main(String[] args) {

        int p = 1;

        while (p <= 2) {

            String personName;
            double heightM;
            double weightKg;
            int personAge;
            double dailyActivity;
            double dailyWater;
            double dailySleep;

            if (p == 1) {
                personName = "Meera";
                heightM = 1.65;
                weightKg = 60;
                personAge = 24;
                dailyActivity = 1.5;
                dailyWater = 2.5;
                dailySleep = 8;
            } else {
                personName = "Rahul";
                heightM = 1.70;
                weightKg = 85;
                personAge = 27;
                dailyActivity = 0.5;
                dailyWater = 1.5;
                dailySleep = 6;
            }

            double bmiValue = weightKg / (heightM * heightM);
            double bmiFinal = Math.round(bmiValue * 100) / 100.0;

            String bmiCategory;
            if (bmiFinal < 18.5) {
                bmiCategory = "Underweight";
            } else if (bmiFinal < 25) {
                bmiCategory = "Normal";
            } else if (bmiFinal < 30) {
                bmiCategory = "Overweight";
            } else {
                bmiCategory = "Obese";
            }

            boolean isActivityGood = dailyActivity >= 1;
            boolean isWaterGood = dailyWater >= 2;
            boolean isSleepGood = dailySleep >= 7 && dailySleep <= 9;

            String activityStatus = isActivityGood ? "Good" : "Needs Improvement";
            String waterStatus = isWaterGood ? "Good" : "Needs Improvement";
            String sleepStatus = isSleepGood ? "Healthy" : "Not Healthy";

            boolean isHealthy = bmiCategory.equals("Normal") && isActivityGood && isWaterGood && isSleepGood;

            System.out.println("HEALTH AND FITNESS REPORT");
            System.out.println();
            System.out.println("Name: " + personName);
            System.out.println("BMI: " + bmiFinal);
            System.out.println("BMI Category: " + bmiCategory);
            System.out.println();
            System.out.println("Activity Status: " + activityStatus);
            System.out.println("Water Intake Status: " + waterStatus);
            System.out.println("Sleep Status: " + sleepStatus);
            System.out.println();

            if (isHealthy) {
                System.out.println("Overall Fitness Status: HEALTHY");
                System.out.println("Message: Continue maintaining the same routine.");
            } else {
                System.out.println("Overall Fitness Status: NEEDS IMPROVEMENT");
                System.out.println("Message: Work on activity, water intake and sleep to improve fitness.");
            }

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            p++;
        }
    }
}
