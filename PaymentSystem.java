abstract class Payment {
    String paymentMethod;
    Payment(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    abstract void makePayment();
}
class UPI extends Payment {
    UPI() {
        super("UPI");
    }
    @Override
    void makePayment() {
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Processing your payment....");
        System.out.println("Payment successful!");
    }
}
class NetBanking extends Payment {
    NetBanking() {
        super("Net Banking");
    }
    @Override
    void makePayment() {
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Verifying bank credentials");
        System.out.println("Payment successful!");
    }
}
class CreditCard extends Payment {
    CreditCard() {
        super("Credit Card");
    }
    @Override
    void makePayment() {
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Verifying card details");
        System.out.println("Payment successful!");
    }
}
public class PaymentSystem {
    public static void main(String[] args) {
        Payment p1 = new UPI();
        Payment p2 = new NetBanking();
        Payment p3 = new CreditCard();
        p1.makePayment();
        System.out.println();
        p2.makePayment();
        System.out.println();
        p3.makePayment();
    }
}
