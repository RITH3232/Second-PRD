public class Main {
    public static void main(String[] args) {

        String productName = "Headphones";
        double price = 5000;
        int quantity = 1;
        int customerCategory = 2;   // 1 = Regular, 2 = Student, 3 = Premium
        boolean isMember = true;
        double taxPercent = 18;
        double deliveryCharge = 100;

        double originalAmount = price * quantity;

        double discountRate;
        switch (customerCategory) {
            case 1:
                discountRate = 0.05;
                break;
            case 2:
                discountRate = 0.10;
                break;
            case 3:
                discountRate = 0.15;
                break;
            default:
                discountRate = 0;
                break;
        }

        double customerDiscount = originalAmount * discountRate;
        double membershipDiscount = isMember ? originalAmount * 0.05 : 0;

        double amountAfterDiscount = originalAmount - customerDiscount - membershipDiscount;

        double taxAmount = amountAfterDiscount * taxPercent / 100;

        double finalAmount = amountAfterDiscount + taxAmount + deliveryCharge;

        String benefitStatus = isMember ? "Membership benefit applied." : "No membership benefit.";

        System.out.println("PURCHASE BILL");
        System.out.println();
        System.out.println("Product: " + productName);
        System.out.println("Original Amount: " + originalAmount);
        System.out.println("Customer Discount: " + customerDiscount);
        System.out.println("Membership Discount: " + membershipDiscount);
        System.out.println("Amount After Discount: " + amountAfterDiscount);
        System.out.println("Tax Amount: " + taxAmount);
        System.out.println("Delivery Charge: " + deliveryCharge);
        System.out.println();
        System.out.println("Final Payable Amount: " + finalAmount);
        System.out.println("Benefit Status: " + benefitStatus);
    }
}
