import java.util.Scanner;
public class BankWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Account Balance: ");
            double balance = sc.nextDouble();
            System.out.print("Enter Withdrawal Amount: ");
            double amount = sc.nextDouble();
            if (amount > balance || amount <= 0) {
                throw new IllegalArgumentException("Invalid withdrawal amount!");
            }
            double remainingBalance = balance - amount;
            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: " + remainingBalance);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
