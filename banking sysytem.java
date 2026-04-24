import java.util.Scanner;

class BankAccount {
    String accountHolderName;
    int accountNumber;
    String accountType;
    double balance;

    BankAccount(String accountHolderName, int accountNumber, String accountType, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited successfully.");
            System.out.println("Updated Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn successfully.");
            System.out.println("Remaining Balance: " + balance);
        }
    }

    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    void displayAccountDetails() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Number     : " + accountNumber);
        System.out.println("Account Type       : " + accountType);
        System.out.println("Balance            : " + balance);
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("====== Welcome to Banking System ======");

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Type (Savings/Current): ");
        String accType = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount userAccount = new BankAccount(name, accNo, accType, balance);

        int choice;

        do {
            System.out.println("\n====== Banking Menu ======");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    userAccount.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    userAccount.withdraw(withdrawAmount);
                    break;

                case 3:
                    userAccount.checkBalance();
                    break;

                case 4:
                    userAccount.displayAccountDetails();
                    break;

                case 5:
                    System.out.println("Thank you for using Banking System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}