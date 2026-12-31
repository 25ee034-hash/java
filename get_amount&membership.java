import java.util.Scanner;
class get_amount_membership {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your purchase amount:");
        double amount = sc.nextDouble();
        System.out.println("Enter your membership type (1 for Regular, 2 for premium);");
        int membershipType = sc.nextInt();
        double disc;
        if (amount >= 5000) {
            if (membershipType == 1) {
                disc = amount * 0.10;
                System.out.println("You are eligible for a 10% discount.");
            } else if (membershipType == 2) {
                disc = amount * 0.20;
                System.out.println("You are eligible for a 20% discount.");
            } else {
                disc = 0;
                System.out.println("Invalid membership type.");
            }
        } else if (amount >= 2000) {
            disc = amount * 0.05;
            System.out.println("You are eligible for a 5% discount.");
        } else {
            disc = 0;
            System.out.println("You are not eligible for any discount.");
        }
        System.out.println("Discount amount:" + disc);
        System.out.println("Final bill:" + (amount - disc));
    }
}
