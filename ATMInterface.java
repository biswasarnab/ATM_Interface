import java.util.Scanner;


class BankAccount {

    private double balance;

  
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

  
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");

        } else if (amount > balance) {
            System.out.println("Insufficient balance.");

        } else {
            balance -= amount;
            System.out.println("Successfully withdrawn: " + amount);
        }
    }

    // Check Balance Method
    public double checkBalance() {
        return balance;
    }
}

// ATM Class
class ATM {

    private BankAccount account;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
    }

    // ATM Menu
    public void showMenu() {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Current Balance: " + account.checkBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}

// Main Class
public class ATMInterface {

    public static void main(String[] args) {

        // Initial account balance
        BankAccount userAccount = new BankAccount(10000);

        // Create ATM object
        ATM atm = new ATM(userAccount);

        // Start ATM
        atm.showMenu();
    }
}