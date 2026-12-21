public class BankAccount {
    private double balance;
    public void deposit(double amount){
        if(amount>0){
            balance = balance +  amount;
            System.out.println("Amount deposited: "+amount);
        } else{
            System.out.println("Invalid deposit");
        }
    }
    public void withdraw(double amount){
        if(amount>0&&amount<=balance){
            balance -= amount;
            System.out.println("Amount withdrawed: "+amount); 
        }
        else{
            System.out.println("Insufficient balance");
        }
     }
     public void displayBalance(){
        System.out.println("Balance: "+balance);
     }
     public static void main(String[] args){
        BankAccount account = new BankAccount();
        account.deposit(2000);
        account.withdraw(1000);
        account.displayBalance();
     }
}
