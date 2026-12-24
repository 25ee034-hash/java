class Payment {
    double amount;
    Payment(double amount) {
        this.amount = amount;
    }
    void processPayment() {
        System.out.println("Processing payment");
    }
}
class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}
class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("\nCredit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}
class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("\nCash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}
public class payment_poly {
    public static void main(String[] args) {
        Payment p;
        p = new UPIPayment(1500);
        p.processPayment();
        p = new CreditCardPayment(2500);
        p.processPayment();
        p = new CashPayment(500);
        p.processPayment();
    }
}