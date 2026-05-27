package accout;

public class Account {

    protected int accountNum;
    protected double balance;

    // Constructor
    public Account(int accountNum, double balance) {
        this.accountNum = accountNum;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {

        balance = balance + amount;

        System.out.println(amount + " Deposited");
        System.out.println("Current Balance: " + balance);
    }

    // Withdraw method
    public void withdraw(double amount) {

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println(amount + " Withdrawal");
            System.out.println("Remaining Balance: " + balance);

        } else {

            System.out.println("Insufficient Balance!");
        }
    }

    // Get balance method
    public double getBalance() {
        return balance;
    }
}