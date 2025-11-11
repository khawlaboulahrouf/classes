public class BankAcocount {
    int accountNumber;
    double balance;
    public BankAcocount(int accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(double amount){
        balance += amount;
        System.out.println(amount + " desposited successfully");
    }
    public void withdraw(double amount){
        if(amount <= balance){
            balance -= amount;
            System.out.println(amount + " withdrawn successfully");
        }else {
            System.out.println("Insufficient funds");
        }
    }
    public void display(){
        System.out.print(accountNumber + "accountNumber ");
        System.out.println(balance + "balance");
    }
    public static void main(String[]args){
        BankAcocount acc = new BankAcocount(12,5000);
        acc.display();
        acc.deposit(5000);
        acc.display();
        acc.withdraw(6000);
        acc.display();
    }
}
