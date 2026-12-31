import java.util.Scanner;

public class electric_bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of units consumed:");
        int units = sc.nextInt();
        double bill;

        if (units < 0) {
            System.out.println("Invalid number of units.");
        } else if (units <= 100) {
            bill = units * 1.5;
            System.out.println("Your electricity bill is: " + bill);
        } else if (units <= 200) {
            bill = units *2.5;
            System.out.println("Your electricity bill is: " + bill);
        } else if (units <= 300) {
            bill = units *4.0;
            System.out.println("Your electricity bill is: " + bill);
        } else {
            bill = units *5.0;
            System.out.println("Your electricity bill is: " + bill);
        }
    }
    
}
