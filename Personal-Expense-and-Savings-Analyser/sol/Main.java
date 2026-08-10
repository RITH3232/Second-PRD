public class Main {
    public static void main(String[] args) {

        int month = 1;

        do {

            double monthlyIncome;
            double homeContribution;
            double rentAmount;
            double foodAmount;
            double travelAmount;
            double educationAmount;
            double otherAmount;

            if (month == 1) {
                monthlyIncome = 70000;
                homeContribution = 15000;
                rentAmount = 15000;
                foodAmount = 10000;
                travelAmount = 5000;
                educationAmount = 3000;
                otherAmount = 2000;
            } else {
                monthlyIncome = 40000;
                homeContribution = 8000;
                rentAmount = 10000;
                foodAmount = 8000;
                travelAmount = 3000;
                educationAmount = 2000;
                otherAmount = 2000;
            }

            double totalExpense = homeContribution + rentAmount + foodAmount + travelAmount + educationAmount + otherAmount;
            double savingsAmount = monthlyIncome - totalExpense;

            double expensePercentage = (totalExpense / monthlyIncome) * 100;
            double savingsPercentage = (savingsAmount / monthlyIncome) * 100;

            boolean expensesExceedIncome = totalExpense > monthlyIncome;

            String financialCategory;
            String improvementMessage;

            if (savingsPercentage < 10) {
                financialCategory = "Critical";
                improvementMessage = "Savings are very low. Reduce expenses immediately.";
            } else if (savingsPercentage < 20) {
                financialCategory = "Needs Improvement";
                improvementMessage = "Try to increase your savings percentage.";
            } else if (savingsPercentage < 30) {
                financialCategory = "Good";
                improvementMessage = "Savings are healthy but can be improved.";
            } else {
                financialCategory = "Excellent";
                improvementMessage = "Great job maintaining excellent savings.";
            }

            System.out.println("MONTHLY FINANCIAL REPORT");
            System.out.println();
            System.out.println("Monthly Income: " + monthlyIncome);
            System.out.println("Total Expenses: " + totalExpense);
            System.out.println("Savings: " + savingsAmount);
            System.out.println();
            System.out.printf("Expense Percentage: %.2f%%\n", expensePercentage);
            System.out.printf("Savings Percentage: %.2f%%\n", savingsPercentage);
            System.out.println();
            System.out.println("Expenses Exceed Income: " + (expensesExceedIncome ? "Yes" : "No"));
            System.out.println("Financial Category: " + financialCategory);
            System.out.println("Message: " + improvementMessage);

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            month++;

        } while (month <= 2);
    }
}
