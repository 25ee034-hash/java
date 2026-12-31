class Payment{
    void pay(String mode, double amount){
        System.out.println("Paying"+amount+"via"+mode);
    }
}
class UpiPayment extends Payment{
    @Override
    void pay(String mode, double amount){
        System.out.println("Zero-free UPI"+amount+mode);
    }
}
public class payment {
    public static void main(String[] args){
        Payment p = new UpiPayment();
        p.pay("Gpay",1200.50);
    }
}
