public class Bank {
    String name;
    long accountNumber;
    String bankName;
    double balance;
    void display() {
        System.out.println("Account holder: " + name);
        System.out.println("Account number: " + accountNumber);
        System.out.println("Bank name: " + bankName);
        System.out.println("Balance: " + balance);
        System.out.println("----------------------");
    }
    public static void main(String[] args) {
        Bank b1 = new Bank();
        b1.name = "Mohan";
        b1.accountNumber = 123456789;
        b1.bankName = "Indian Bank";
        b1.balance = 25000;
        b1.display();
        Bank b2 = new Bank();
        b2.name = "Sam";
        b2.accountNumber = 987654321;
        b2.bankName = "SBI";
        b2.balance = 35000;
        b2.display();
    }
}

