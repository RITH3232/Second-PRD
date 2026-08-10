public class Main {
    public static void main(String[] args) {

        int scenario = 1;

        do {

            double income;
            double home;
            double rent;
            double food;
            double travel;
            double education;
            double other;

            if (scenario == 1) {
                income = 70000;
                home = 15000;
                rent = 15000;
                food = 10000;
                travel = 5000;
                education = 3000;
                other = 2000;
            } else {
                income = 40000;
                home = 8000;
                rent = 10000;
                food = 8000;
                travel = 3000;
                education = 2000;
                other = 2000;
            }

            double totalExpenses = home + rent + food + travel + education + other;
            double remaining = income - totalExpenses;

            double expensePercent = totalExpenses / income * 100;
            double savingsPercent = remaining / income * 100;

            boolean overBudget = totalExpenses > income;

            String category;
            String message;

            if (savingsPercent < 10) {
                category = "Critical";
                message = "Savings are very low. Reduce expenses immediately.";
            } else if (savingsPercent < 20) {
                category = "Needs Improvement";
                message = "Try to increase your savings percentage.";
            } else if (savingsPercent < 30) {
                category = "Good";
                message = "Savings are healthy but can be improved.";
            } else {
                category = "Excellent";
                message = "Great job maintaining excellent savings.";
            }

            System.out.println("MONTHLY FINANCIAL REPORT");
            System.out.println();
            System.out.println("Monthly Income: " + income);
            System.out.println("Total Expenses: " + totalExpenses);
            System.out.println("Savings: " + remaining);
            System.out.println();
            System.out.printf("Expense Percentage: %.2f%%\n", expensePercent);
            System.out.printf("Savings Percentage: %.2f%%\n", savingsPercent);
            System.out.println();
            System.out.println("Expenses Exceed Income: " + (overBudget ? "Yes" : "No"));
            System.out.println("Financial Category: " + category);
            System.out.println("Message: " + message);

            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println();

            scenario++;

        } while (scenario <= 2);
    }
}
