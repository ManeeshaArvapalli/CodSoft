import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() { 
        return balance; 
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance)
            return false;
        balance -= amount;
        return true;
    }
}

class ATM {
    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depAmt = sc.nextDouble();
                    account.deposit(depAmt);
                    System.out.println("Deposit successful. New balance: ₹" + account.getBalance());
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withAmt = sc.nextDouble();
                    if (account.withdraw(withAmt))
                        System.out.println("Withdraw Successful. New balance: ₹" + account.getBalance());
                    else
                        System.out.println("Insufficient Balance");
                    break;

                case 4:
                    System.out.println("Thank you. Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option!");
                    break;
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(5000);
        ATM atm = new ATM(acc);
        atm.start();
    }
}
