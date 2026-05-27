package accout;

public class savingAcc extends Account {

    public savingAcc(int accountNum, double balance) {
        super(accountNum, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= balance) {

            balance -= amount;

            System.out.println(amount + " withdrawn from Saving Account");
            System.out.println("Remaining Balance: " + balance);

        } else {
            System.out.println("Insufficient Balance");
        }
    }
}