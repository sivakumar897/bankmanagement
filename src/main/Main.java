package main;

import java.util.Scanner;

import user.User;
import bank.Bank;
import accout.currentAcc;
import accout.savingAcc;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create user
        User user1 = new User(101, "Vamsi");

        // Create bank
        Bank bank = new Bank();

        // Create accounts
        currentAcc current = new currentAcc(1001, 5000);
        savingAcc saving = new savingAcc(2001, 10000);

        int choice;

        do {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Display User Details");
            System.out.println("2. Welcome Message");
            System.out.println("3. Withdraw from Current Account");
            System.out.println("4. Withdraw from Saving Account");
            System.out.println("5. Deposit to Current Account");
            System.out.println("6. Deposit to Saving Account");
            System.out.println("7. Check Current Account Balance");
            System.out.println("8. Check Saving Account Balance");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    user1.displayuser();
                    break;

                case 2:
                    bank.welcome(user1);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double currentWithdraw = sc.nextDouble();

                    current.withdraw(currentWithdraw);
                    break;

                case 4:
                    System.out.print("Enter amount to withdraw: ");
                    double savingWithdraw = sc.nextDouble();

                    saving.withdraw(savingWithdraw);
                    break;

                case 5:
                    System.out.print("Enter amount to deposit: ");
                    double currentDeposit = sc.nextDouble();

                    current.deposit(currentDeposit);
                    break;

                case 6:
                    System.out.print("Enter amount to deposit: ");
                    double savingDeposit = sc.nextDouble();

                    saving.deposit(savingDeposit);
                    break;

                case 7:
                    System.out.println("Current Account Balance: " 
                            + current.getBalance());
                    break;

                case 8:
                    System.out.println("Saving Account Balance: " 
                            + saving.getBalance());
                    break;

                case 9:
                    System.out.println("Thank You for Using Bank System");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 9);

        sc.close();
    }
}