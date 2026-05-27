package accout;

public class currentAcc extends Account {

    public currentAcc(int accountNum, double balance) {
        super(accountNum, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= balance) {

            balance -= amount;

            System.out.println(amount + " withdrawn from Current Account");
            System.out.println("Remaining Balance: " + balance);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}