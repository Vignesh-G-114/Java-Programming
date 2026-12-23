import java.util.Scanner;

class Bank {

    private String name;
    private long accountNo;
    private double balance;

    // Constructor
    Bank(String name, long accountNo, double balance) {
        this.name = name;
        this.accountNo = accountNo;
        this.balance = balance;
    }

    // Deposit Method
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    // Withdraw Method
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Balance Method
    double getBalance() {
        return balance;
    }

    // Transfer Method
    void transfer(Bank receiver, double amount) {
        if (receiver == this) {
            System.out.println("Cannot transfer to same account!");
        }
        else if (amount > 0 && amount <= balance) {
            balance -= amount;
            receiver.balance += amount;
            System.out.println("Transfer Successful!");
        } else {
            System.out.println("Invalid Amount or Insufficient Balance!");
        }
    }

    // Account Details
    void display() {
        System.out.println("\nAccount Holder: " + name);
        System.out.println("Account Number: " + accountNo);
        System.out.println("Balance: Rs." + balance);
    }
}

public class BankingManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CREATE ACCOUNT =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long acc = sc.nextLong();

        System.out.print("Enter Initial Balance: ");
        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid Initial Balance!");
            sc.close();
            return;
        }

        Bank obj = new Bank(name, acc, amount);

        // Second account for transfer
        Bank receiver = new Bank("Receiver", 987654, 1000);

        int choice;

        do {
            System.out.println("\n===== BANKING MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transfer Money");
            System.out.println("5. Account Details");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Amount: ");
                    obj.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    obj.withdraw(sc.nextDouble());
                    break;

                case 3:
                    System.out.println(
                        "Balance: Rs." + obj.getBalance());
                    break;

                case 4:
                    System.out.print("Enter Transfer Amount: ");
                    obj.transfer(receiver, sc.nextDouble());
                    break;

                case 5:
                    obj.display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
