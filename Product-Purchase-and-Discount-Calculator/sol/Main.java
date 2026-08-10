public class Main {
    public static void main(String[] args) {

        String product = "Headphones";
        double productPrice = 5000;
        int qty = 1;
        int category = 2;   // 1 = Regular, 2 = Student, 3 = Premium
        boolean hasMembership = true;
        double taxRate = 18;
        double delivery = 100;

        double originalAmount = productPrice * qty;

        double discountPercent;
        switch (category) {
            case 1:
                discountPercent = 0.05;
                break;
            case 2:
                discountPercent = 0.10;
                break;
            case 3:
                discountPercent = 0.15;
                break;
            default:
                discountPercent = 0;
                break;
        }

        double custDiscountAmount = originalAmount * discountPercent;
        double memberDiscountAmount = hasMembership ? originalAmount * 0.05 : 0;

        double amountAfterDiscount = originalAmount - custDiscountAmount - memberDiscountAmount;

        double taxAmount = amountAfterDiscount * taxRate / 100;

        double payableAmount = amountAfterDiscount + taxAmount + delivery;

        String benefitStatus = hasMembership ? "Membership benefit applied." : "No membership benefit.";

        System.out.println("PURCHASE BILL");
        System.out.println();
        System.out.println("Product: " + product);
        System.out.println("Original Amount: " + originalAmount);
        System.out.println("Customer Discount: " + custDiscountAmount);
        System.out.println("Membership Discount: " + memberDiscountAmount);
        System.out.println("Amount After Discount: " + amountAfterDiscount);
        System.out.println("Tax Amount: " + taxAmount);
        System.out.println("Delivery Charge: " + delivery);
        System.out.println();
        System.out.println("Final Payable Amount: " + payableAmount);
        System.out.println("Benefit Status: " + benefitStatus);
    }
}
