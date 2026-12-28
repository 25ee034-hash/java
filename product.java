import java.util.Scanner;
public class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Product Quantity: ");
            int quantity = sc.nextInt();
            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero");
            }
            int totalPrice = quantity * 100;
            System.out.println("Quantity: " + quantity);
            System.out.println("Total Price: Rs." + totalPrice);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}